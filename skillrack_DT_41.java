/*
DAILY TEST
ProgramID-8473
SkillRack
Largest First - Array Rotation
The program must rotate the integer array arr passed to the function rotateArr such that the first integer of the rotated array will be the largest integer in the array. N denotes the size of the array.
Example Input/Output 1:
Input:
5
21543
12345
Output:
54321
Explanation:
The largest integer among the N integers is 5 so 5 is at the first position in the rotated array.
Example Input/Output 2:
Input:
6
12 45
10
78
33
11
Output:
78 33 11 12 45 10
Max Execution Time Limit: 4000 millisecs
*/


// best version

public static void rotateArr(int N, int[] arr) {
    int maxIndex = 0;

    // 1. Find the index of the largest element
    for (int i = 1; i < N; i++) {
        if (arr[i] > arr[maxIndex]) {
            maxIndex = i;
        }
    }

    // 2. Left-rotate the array by maxIndex positions
    if (maxIndex > 0) {
        reverse(arr, 0, maxIndex - 1);
        reverse(arr, maxIndex, N - 1);
        reverse(arr, 0, N - 1);
    }
}

private static void reverse(int[] arr, int start, int end) {
    while (start < end) {
        int temp = arr[start];
        arr[start] = arr[end];
        arr[end] = temp;
        start++;
        end--;
    }
}

/*
private static void rotateArr(int a[], int N) {
    int n = N;
    int max=a[0];
    for(int i=1;i<n;i++){
        max=Math.max(max,a[i]);
    }
    for(int i=1;i<=n;i++){
        int t=a[n-1];
        for(int j=n-1;j>0;j--){
            a[j]=a[j-1];
        }
        a[0]=t;
        if(a[0]==max)
        break;
    }
    
}
*/

