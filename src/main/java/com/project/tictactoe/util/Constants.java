package com.project.tictactoe.util;

import java.awt.Color;
import java.awt.Font;

/**
 * Centralized constants for the application.
 * <p>
 * All UI design tokens (colors, fonts, dimensions, spacing) are defined here
 * to ensure consistency and make theming changes straightforward.
 * </p>
 */
public final class Constants {

    private Constants() {
        // Utility class — prevent instantiation
    }

    // ======================== Window Dimensions ========================

    /** Main window width in pixels. */
    public static final int WINDOW_WIDTH = 550;

    /** Main window height in pixels. */
    public static final int WINDOW_HEIGHT = 850;

    /** Board cell size in pixels. */
    public static final int CELL_SIZE = 140;

    /** Gap between board cells in pixels. */
    public static final int CELL_GAP = 6;

    /** Corner radius for rounded UI elements. */
    public static final int CORNER_RADIUS = 16;

    // ======================== Color Palette ========================

    /** Primary background — deep charcoal. */
    public static final Color BG_PRIMARY = new Color(0x1E1E2E);

    /** Secondary background — slightly lighter for cards/panels. */
    public static final Color BG_SECONDARY = new Color(0x2A2A3D);

    /** Tertiary background — used for hover states and borders. */
    public static final Color BG_TERTIARY = new Color(0x363650);

    /** Surface color for elevated elements like buttons. */
    public static final Color BG_SURFACE = new Color(0x313145);

    /** Primary accent — indigo. */
    public static final Color ACCENT_PRIMARY = new Color(0x6366F1);

    /** Accent hover state. */
    public static final Color ACCENT_HOVER = new Color(0x818CF8);

    /** Player X color — teal. */
    public static final Color COLOR_X = new Color(0x14B8A6);

    /** Player X color — lighter teal for glow. */
    public static final Color COLOR_X_GLOW = new Color(0x14B8A6, true);

    /** Player O color — rose. */
    public static final Color COLOR_O = new Color(0xF43F5E);

    /** Player O color — lighter rose for glow. */
    public static final Color COLOR_O_GLOW = new Color(0xF43F5E, true);

    /** Winning cell highlight — golden amber. */
    public static final Color COLOR_WIN = new Color(0xFBBF24);

    /** Winning cell background glow. */
    public static final Color COLOR_WIN_BG = new Color(251, 191, 36, 30);

    /** Primary text — off-white. */
    public static final Color TEXT_PRIMARY = new Color(0xE2E8F0);

    /** Secondary text — muted gray. */
    public static final Color TEXT_SECONDARY = new Color(0x94A3B8);

    /** Subtle text — dimmed. */
    public static final Color TEXT_SUBTLE = new Color(0x64748B);

    /** Success green for positive feedback. */
    public static final Color COLOR_SUCCESS = new Color(0x22C55E);

    /** Draw/neutral color. */
    public static final Color COLOR_DRAW = new Color(0xA78BFA);

    /** Transparent overlay for disabled state. */
    public static final Color OVERLAY_DISABLED = new Color(0, 0, 0, 80);

    /** Board grid line color. */
    public static final Color GRID_LINE_COLOR = new Color(0x4A4A6A);

    // ======================== Typography ========================

    /** Base font family — clean sans-serif. */
    public static final String FONT_FAMILY = "Segoe UI";

    /** Title font — large bold. */
    public static final Font FONT_TITLE = new Font(FONT_FAMILY, Font.BOLD, 28);

    /** Subtitle font. */
    public static final Font FONT_SUBTITLE = new Font(FONT_FAMILY, Font.PLAIN, 16);

    /** Status bar font. */
    public static final Font FONT_STATUS = new Font(FONT_FAMILY, Font.BOLD, 18);

    /** Score label font. */
    public static final Font FONT_SCORE_LABEL = new Font(FONT_FAMILY, Font.PLAIN, 12);

    /** Score value font — large bold number. */
    public static final Font FONT_SCORE_VALUE = new Font(FONT_FAMILY, Font.BOLD, 32);

    /** Button font. */
    public static final Font FONT_BUTTON = new Font(FONT_FAMILY, Font.BOLD, 13);

    /** Mode selector font. */
    public static final Font FONT_MODE = new Font(FONT_FAMILY, Font.BOLD, 12);

    /** Dialog title font. */
    public static final Font FONT_DIALOG_TITLE = new Font(FONT_FAMILY, Font.BOLD, 24);

    /** Dialog message font. */
    public static final Font FONT_DIALOG_MESSAGE = new Font(FONT_FAMILY, Font.PLAIN, 15);

    // ======================== Spacing ========================

    /** Standard padding for panels. */
    public static final int PADDING = 16;

    /** Small padding. */
    public static final int PADDING_SM = 8;

    /** Large padding. */
    public static final int PADDING_LG = 24;

    /** Stroke width for drawing X and O marks. */
    public static final float MARK_STROKE_WIDTH = 8.0f;

    /** Grid line stroke width. */
    public static final float GRID_STROKE_WIDTH = 3.0f;

    // ======================== Animation ========================

    /** AI move delay in milliseconds. */
    public static final int AI_MOVE_DELAY_MS = 400;

    /** Game over dialog delay in milliseconds. */
    public static final int GAME_OVER_DELAY_MS = 600;

    // ======================== Game ========================

    /** Board dimension (3 for standard Tic-Tac-Toe). */
    public static final int BOARD_SIZE = 3;
}
