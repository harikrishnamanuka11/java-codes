class main{
    public static void main(String args[]){
        int arr[]={1,2,3,4,5};
        int k=4;
        boolean found = false;
        for(int i=0;i<arr.length;i++){
            if(arr[i]==k){
                found=true;
                System.out.println(found);
            }
        }
        if(! found){
            System.out.print(found);
        }
    }
}