class OffsetIndexEntry {
    long logicalOffset;
    long physicalPosition;

    OffsetIndexEntry(long logicalOffset, long physicalPosition) {
        this.logicalOffset = logicalOffset;
        this.physicalPosition = physicalPosition;
    }
}

public class KafkaSparseOffsetIndex {

    static OffsetIndexEntry findNearestOffset(OffsetIndexEntry[] index, long targetOffset) {
        if (index == null || index.length == 0) {
            return null;
        }

        int low = 0;
        int high = index.length - 1;
        OffsetIndexEntry nearest = null;

        while (low <= high) {
            int mid = low + (high - low) / 2;

            if (index[mid].logicalOffset <= targetOffset) {
                nearest = index[mid];
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }

        return nearest;
    }

    static void sequentialScan(long startOffset, long targetOffset) {
        if (startOffset > targetOffset) {
            System.out.println("Target offset is before the nearest indexed offset.");
            return;
        }

        System.out.println("Jumped to nearest indexed offset: " + startOffset);

        for (long offset = startOffset; offset <= targetOffset; offset++) {
            System.out.println("Scanning record at offset: " + offset);
        }

        System.out.println("Target record found at offset: " + targetOffset);
    }

    public static void main(String[] args) {

        OffsetIndexEntry[] sparseIndex = {
            new OffsetIndexEntry(0, 0),
            new OffsetIndexEntry(1000, 4096),
            new OffsetIndexEntry(2000, 8192),
            new OffsetIndexEntry(3000, 12288),
            new OffsetIndexEntry(4000, 16384),
            new OffsetIndexEntry(5000, 20480),
            new OffsetIndexEntry(6000, 24576),
            new OffsetIndexEntry(7000, 28672),
            new OffsetIndexEntry(8000, 32768),
            new OffsetIndexEntry(9000, 36864)
        };

        long targetOffset = 7005;

        OffsetIndexEntry nearest = findNearestOffset(sparseIndex, targetOffset);

        System.out.println("Apache Kafka Sparse Offset Index Lookup");
        System.out.println("---------------------------------------");

        if (nearest != null) {
            System.out.println("Target Offset: " + targetOffset);
            System.out.println("Nearest Index Offset <= Target: " + nearest.logicalOffset);
            System.out.println("Physical Byte Position: " + nearest.physicalPosition);
            System.out.println();

            sequentialScan(nearest.logicalOffset, targetOffset);
        } else {
            System.out.println("No suitable sparse index entry found.");
        }

        System.out.println("\nTime Complexity:");
        System.out.println("Binary Search in sparse index = O(log n_index)");
        System.out.println("Sequential scan after jump = O(k)");
        System.out.println("Overall lookup = O(log n_index + k)");

        System.out.println("\nIndex Density Trade-off:");
        System.out.println("Dense index: faster seek, but uses more memory.");
        System.out.println("Sparse index: less memory, but more scan after jump.");
        System.out.println("Kafka favours sparse indexing to keep memory usage low");
        System.out.println("while still allowing fast offset lookup.");
    }
}
