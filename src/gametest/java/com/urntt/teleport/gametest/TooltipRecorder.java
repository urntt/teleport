package com.urntt.teleport.gametest;

import org.jspecify.annotations.Nullable;

/**
 * The last tooltip vanilla drew, recorded by the test-only {@code GuiGraphicsExtractorMixin} on the render thread.
 */
public final class TooltipRecorder {
	/** Vanilla draws the tooltip's frame this many GUI pixels around its text ({@code TooltipRenderUtil}). */
	private static final int PADDING = 3;

	private static volatile @Nullable Frame last;

	private TooltipRecorder() {
	}

	/**
	 * Where a tooltip was drawn: its number of lines and its frame, in GUI pixels, on a screen of the given size.
	 */
	public record Frame(int lines, int left, int top, int right, int bottom, int screenWidth, int screenHeight) {
		public boolean fitsOnScreen() {
			return this.left >= 0 && this.top >= 0 && this.right <= this.screenWidth && this.bottom <= this.screenHeight;
		}
	}

	public static void record(final int lines, final int textX, final int textY, final int textWidth, final int textHeight,
			final int screenWidth, final int screenHeight) {
		last = new Frame(lines, textX - PADDING, textY - PADDING, textX + textWidth + PADDING, textY + textHeight + PADDING,
				screenWidth, screenHeight);
	}

	public static void clear() {
		last = null;
	}

	public static @Nullable Frame last() {
		return last;
	}
}
