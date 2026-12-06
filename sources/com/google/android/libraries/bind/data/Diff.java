package com.google.android.libraries.bind.data;

/* loaded from: classes.dex */
public final class Diff implements Comparable<Diff> {
    final int endPosition;
    final int startPosition;
    final int type;

    private Diff(int type, int startPosition, int endPosition) {
        this.type = type;
        this.startPosition = startPosition;
        this.endPosition = endPosition;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Diff merge(Diff first, Diff second) {
        int i = first.type;
        if (i != second.type) {
            throw new IllegalArgumentException("Cannot merge diffs with different types.");
        }
        if (i == 2) {
            throw new IllegalArgumentException("Cannot merge MOVE diffs.");
        }
        if (!second.overlaps(first)) {
            throw new IllegalArgumentException("Cannot merge non-overlapping diffs.");
        }
        if (first.type == 0) {
            return new Diff(first.type, first.startPosition, second.endPosition + 1);
        }
        return new Diff(first.type, first.startPosition, second.endPosition);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean overlaps(Diff prior) {
        int i = this.type;
        if (i != prior.type || i == 2) {
            return false;
        }
        if (i == 0) {
            return this.startPosition == prior.startPosition && this.endPosition == prior.endPosition;
        } else if (i == 1 || i == 3) {
            return this.startPosition == prior.endPosition + 1;
        } else {
            throw new IllegalArgumentException("Unknown type.");
        }
    }

    public static Diff insertion(int position, int numItems) {
        return new Diff(1, position, (numItems + position) - 1);
    }

    public static Diff removal(int position, int numItems) {
        return new Diff(0, position, (numItems + position) - 1);
    }

    public static Diff move(int startPosition, int endPosition) {
        return new Diff(2, startPosition, endPosition);
    }

    public static Diff change(int position) {
        return new Diff(3, position, position);
    }

    public int getNumItems() {
        return (this.endPosition - this.startPosition) + 1;
    }

    public String toString() {
        String typeToString = typeToString(this.type);
        int i = this.startPosition;
        int i2 = this.endPosition;
        StringBuilder sb = new StringBuilder(String.valueOf(typeToString).length() + 63);
        sb.append("Diff{type=");
        sb.append(typeToString);
        sb.append(", startPosition=");
        sb.append(i);
        sb.append(", endPosition=");
        sb.append(i2);
        sb.append('}');
        return sb.toString();
    }

    private static String typeToString(int type) {
        if (type != 0) {
            if (type != 1) {
                if (type != 2) {
                    if (type == 3) {
                        return "Change";
                    }
                    return "";
                }
                return "Move";
            }
            return "Insertion";
        }
        return "Removal";
    }

    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        Diff diff = (Diff) o;
        if (this.endPosition == diff.endPosition && this.startPosition == diff.startPosition && this.type == diff.type) {
            return true;
        }
        return false;
    }

    @Override // java.lang.Comparable
    public int compareTo(Diff another) {
        int i = this.type;
        int i2 = another.type;
        if (i != i2) {
            return compareInt(i, i2);
        }
        return compareInt(this.startPosition, another.startPosition);
    }

    private static int compareInt(int lhs, int rhs) {
        if (lhs < rhs) {
            return -1;
        }
        return lhs == rhs ? 0 : 1;
    }

    public int hashCode() {
        return (((this.type * 31) + this.startPosition) * 31) + this.endPosition;
    }
}
