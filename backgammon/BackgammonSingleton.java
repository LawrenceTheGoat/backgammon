package backgammon;

public class BackgammonSingleton {
	private static BackgammonSingleton single_instance = null;
	  
    // Declaring a variable of type String
    public String s;
  
    // Constructor of this class
    // Here private constructor is used to
    // restricted to this class itself
    private BackgammonSingleton()
    {
        s = "Hello I am a string part of Singleton class";
    }
  
    // Method
    // Static method to create instance of Singleton class
    public static BackgammonSingleton Backgammon()
    {
        // To ensure only one instance is created
        if (single_instance == null) {
            single_instance = new BackgammonSingleton();
        }
        return single_instance;
    }
}
