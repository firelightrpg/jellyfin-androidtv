package org.jellyfin.androidtv.ui.playback

import io.kotest.core.spec.style.FunSpec
import io.kotest.matchers.shouldBe

class SeekGridHelperTests : FunSpec({
	test("forward skip snaps to next 30s boundary") {
		SeekGridHelper.computeSnappedTarget(0L, 30_000L) shouldBe 30_000L
		SeekGridHelper.computeSnappedTarget(14_000L, 30_000L) shouldBe 30_000L
		SeekGridHelper.computeSnappedTarget(28_400L, 30_000L) shouldBe 30_000L
	}

	test("forward skip within 1.5s of boundary advances full interval") {
		SeekGridHelper.computeSnappedTarget(29_000L, 30_000L) shouldBe 60_000L
		SeekGridHelper.computeSnappedTarget(30_000L, 30_000L) shouldBe 60_000L
		SeekGridHelper.computeSnappedTarget(58_500L, 30_000L) shouldBe 90_000L
	}

	test("four rapid forward skips step cleanly along 30s grid") {
		var pos = 14_000L
		repeat(4) {
			pos = SeekGridHelper.computeSnappedTarget(pos, 30_000L)
		}
		pos shouldBe 120_000L
	}

	test("backward skip snaps to previous 15s boundary") {
		SeekGridHelper.computeSnappedTarget(47_000L, -15_000L) shouldBe 45_000L
		SeekGridHelper.computeSnappedTarget(44_000L, -15_000L) shouldBe 30_000L
		SeekGridHelper.computeSnappedTarget(10_000L, -15_000L) shouldBe 0L
	}

	test("backward skip within 1.5s of boundary steps back full interval") {
		SeekGridHelper.computeSnappedTarget(46_000L, -15_000L) shouldBe 30_000L
		SeekGridHelper.computeSnappedTarget(45_000L, -15_000L) shouldBe 30_000L
		SeekGridHelper.computeSnappedTarget(15_000L, -15_000L) shouldBe 0L
		SeekGridHelper.computeSnappedTarget(1_000L, -15_000L) shouldBe 0L
	}
})
