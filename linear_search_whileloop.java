class whileloop{
    public static void main(String args[]){
        int a[]={1,2,3,4,5};
        int k=4;
        boolean found = false;
        int i=0;
        while(i<a.length){
            if(a[i]==k){
                System.out.print("found");
                found=true;
                break;
            }
            i++;
        }
        if(!found){
            System.out.println(found);
        }

    }
}