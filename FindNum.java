public class FindNum{
  static boolean number(int a){
    int[] arr = { 44,30,20,41,33};
    for(int i = 0; i < arr.length;i++){
    if (arr[i] ==a){
      return true;
    }
      return false;
    }
  }
    
  
  public static void main(String[] args){
    System.out.println(number(20));
  }
}
