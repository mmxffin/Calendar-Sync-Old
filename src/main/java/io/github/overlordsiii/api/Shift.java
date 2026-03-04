package io.github.overlordsiii.api;

import java.time.LocalDateTime;
import io.github.overlordsiii.util.TimeUtil;
import java.util.List;

public class Shift {
    private LocalDateTime start;
    private LocalDateTime end;

    public Shift(LocalDateTime start, LocalDateTime end) {
        this.start = start;
        this.end = end;
    }

    public LocalDateTime getEnd() {
        return end;
    }

    public LocalDateTime getStart() {
        return start;
    }

    public void setStart(LocalDateTime start) {
        this.start = start;
    }

    public void setEnd(LocalDateTime end) {
        this.end = end;
    }

    // Wrote this for testing purposes
    public String toString() {
        return start + " " + end;
    }

    public static void combineShiftList(List<Shift> shiftList) {
        for (int i = 0; i < shiftList.size() - 1; i++) {
			//System.out.println(shiftList);
			Shift s1 = shiftList.get(i);
			Shift s2 = shiftList.get(i + 1);
			if (!(s1.getStart().isAfter(s2.getEnd()) || s2.getStart().isAfter(s1.getEnd()))) {
				shiftList.remove(i);
				shiftList.remove(i);
				shiftList.add(i, s1.combine(s2));
			}
		}
    }

    public Shift combine(Shift other) {
        // Other is completely contained within this
        if ((this.start.isBefore(other.start) || this.start.isEqual(other.start)) && (this.end.isAfter(other.end) || this.end.isEqual(other.end))) {
            return this;
        // This is completely contained within other
        } else if ((other.start.isBefore(this.start) || other.start.isEqual(this.start)) && (other.end.isAfter(this.end) || other.end.isEqual(this.end))) {
            return other;
        // Overlapping shifts
        } else {
            return new Shift(TimeUtil.minDate(this.start, other.start), TimeUtil.maxDate(this.end, other.end));
        }
    }
}
