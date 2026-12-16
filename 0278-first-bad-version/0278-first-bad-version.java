/* The isBadVersion API is defined in the parent class VersionControl.
      boolean isBadVersion(int version); */

public class Solution extends VersionControl {
    public int firstBadVersion(int n) {
        // binary search
        // FFFFFFF[T]TTTTTTT
        int left = 1;
        int right = n;
        while(left < right){
            int mid = left + (right - left) / 2; // 3, 4, 5 // FFFFT
            if(! isBadVersion(mid)){// left part, answer can't be it
                left = mid + 1; // 5
            } else {
                right = mid; // 5
            }
        }
        return left;
    }
}