package com.project.tictactoe.util;

import javax.sound.sampled.*;
import java.io.BufferedInputStream;
import java.io.InputStream;

/**
 * Utility class for managing and playing sound effects.
 * <p>
 * Attempts to load .wav files from the classpath. If the files are
 * missing or cannot be played, it fails gracefully without crashing
 * the application, allowing the game to proceed silently.
 * </p>
 */
public final class SoundManager {

    private static final String SOUNDS_DIR = "/sounds/";
    
    // Sound file names
    private static final String CLICK_SOUND = "click.wav";
    private static final String WIN_SOUND = "win.wav";
    private static final String DRAW_SOUND = "draw.wav";
    private static final String ERROR_SOUND = "error.wav";

    private SoundManager() {
        // Utility class - prevent instantiation
    }

    /**
     * Plays the standard click/move sound.
     */
    public static void playClick() {
        playSound(CLICK_SOUND);
    }

    /**
     * Plays the winning fanfare sound.
     */
    public static void playWin() {
        playSound(WIN_SOUND);
    }

    /**
     * Plays the draw/tie sound.
     */
    public static void playDraw() {
        playSound(DRAW_SOUND);
    }
    
    /**
     * Plays an error/invalid move sound.
     */
    public static void playError() {
        playSound(ERROR_SOUND);
    }

    /**
     * Internal method to load and play a sound file asynchronously.
     * 
     * @param filename the name of the sound file to play
     */
    private static void playSound(String filename) {
        // Run sound playback on a separate thread to avoid blocking the EDT
        Thread soundThread = new Thread(() -> {
            try {
                String path = SOUNDS_DIR + filename;
                InputStream is = SoundManager.class.getResourceAsStream(path);
                
                if (is == null) {
                    // Fail gracefully if sound file is not found
                    // System.err.println("Sound file not found: " + path);
                    return;
                }

                // Wrap in BufferedInputStream to support mark/reset, which AudioSystem requires
                InputStream bufferedIn = new BufferedInputStream(is);
                AudioInputStream audioIn = AudioSystem.getAudioInputStream(bufferedIn);
                
                Clip clip = AudioSystem.getClip();
                clip.open(audioIn);
                clip.start();
                
                // Keep thread alive until sound finishes playing, then clean up
                Thread.sleep(clip.getMicrosecondLength() / 1000);
                clip.close();
                audioIn.close();
                
            } catch (Exception e) {
                // Ignore audio errors to prevent game crashes
                System.err.println("Error playing sound " + filename + ": " + e.getMessage());
            }
        });
        
        soundThread.setDaemon(true); // Don't prevent JVM shutdown
        soundThread.start();
    }
}
