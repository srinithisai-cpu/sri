void main() {
    int[] arr = {87, 32 ,44, 89, 32};
    System.out.println(arr[0]);
    System.out.print("pass mark:");
    for (int i = 0; i <= 4; i++) {

        int val = arr[i];
        if (val >40) {
            System.out.print(val +",");
        }
    }
    System.out.print("\nFail mark:");
    for (int i = 0; i <= 4; i++) {
        int val = arr[i];
        if (val < 40) {
            System.out.print(val +",");
        }
    }
}