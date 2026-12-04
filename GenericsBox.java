public class GenericsBox {
    public static void main(String[] args)
    {
        Box<String> stringBox = new Box<>();
        stringBox.setValue("Hello, Generics!");
        System.out.println(stringBox.getValue());   

        Box<Integer> integerBox = new Box<>();
        integerBox.setValue(42);
        System.out.println(integerBox.getValue());

    }
    
}

class Box<T>
{
    T t;
     void setValue(T t)
     {
        this.t = t;
     }

     T getValue()
     {
        return t;
     }

    }
