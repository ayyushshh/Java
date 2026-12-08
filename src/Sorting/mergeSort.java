package Sorting;

public class mergeSort {
    public static void print(int[] arr){
        for(int ch : arr){
            System.out.print(ch + " ");
        }
    }
    public static void merge(int[] arr, int si, int ei){
        if(si>=ei){
            return;
        }

        int mid = si + (ei-si)/2;//(si+ei)/2
        merge(arr, si, mid);
        merge(arr, mid+1, ei);
        combine(arr, si, mid, ei);
    }
    public static void combine(int[] arr, int si, int mid, int ei){
        int[] temp = new int[ei-si+1];
        int i= si;
        int j=mid+1;
        int k=0;
        while(i<=mid && j<=ei){
            if(arr[i] < arr[j]){
                temp[k] = arr[i];
                i++;
            }else{
                temp[k] = arr[j];
                j++;
            }
            k++;
        }
        while(i<=mid){
            temp[k++] = arr[i++];
        }
        while(j<=ei){
            temp[k++] = arr[j++];
        }
        for(k=0, i=si; k<temp.length; k++, i++){
            arr[i] = temp[k];
        }
    }
    public static void main(String[] args) {
        int[] arr = {6,3,9,5,2,8};
        merge(arr, 0, arr.length-1);
        print(arr);
    }
}
