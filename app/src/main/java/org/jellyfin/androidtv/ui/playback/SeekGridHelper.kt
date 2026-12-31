package org.jellyfin.androidtv.ui.playback

import kotlin.math.abs

/**
 * Pure helper for snap-to-grid skip calculations.
 *
 * Instead of jumping relatively (`basePos + stepMs`), skips snap to exact multiples
 * of `abs(stepMs)` (e.g. `:00`/`:30` for 30s forward, `:00`/`:15`/`:30`/`:45` for 15s back).
 * If `basePosMs` is already within [snapToleranceMs] of a boundary, the jump advances
 * past that boundary so repeated skips never stall on a mark.
 */
object SeekGridHelper {
	const val DEFAULT_SNAP_TOLERANCE_MS = 1_500L

	@JvmStatic
	@JvmOverloads
	fun computeSnappedTarget(
		basePosMs: Long,
		stepMs: Long,
		snapToleranceMs: Long = DEFAULT_SNAP_TOLERANCE_MS,
	): Long {
		val interval = abs(stepMs)
		if (interval == 0L) return basePosMs.coerceAtLeast(0L)
		val pos = basePosMs.coerceAtLeast(0L)

		return if (stepMs > 0L) {
			((pos + snapToleranceMs) / interval + 1L) * interval
		} else {
			if (pos <= snapToleranceMs) {
				0L
			} else {
				val adjusted = pos - snapToleranceMs - 1L
				(adjusted / interval) * interval
			}
		}
	}
}
