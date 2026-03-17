
package SessionBean;

import javax.ejb.Stateless;

/**
 *
 * @author Lenovo
 */
@Stateless
public class calcbean implements calcbeanLocal {

    @Override
    public Integer addition(int a, int b) {
        return (a+b);
    }
    
    @Override
    public Integer subtract(int a, int b) {
        return (a-b);
    }
    
    @Override
    public Integer multiply(int a, int b) {
        return (a*b);
    }
    
    @Override
    public double divide(int a, int b) {
        if(a==0 || b==0){
            return 0;
        }
        return (a/b);
    }
    
    @Override
    public double module(int a, int b) {
        return (a%b);
    }
    
    @Override
    public Integer square(int a) {
        return (a*a);
    }
}
