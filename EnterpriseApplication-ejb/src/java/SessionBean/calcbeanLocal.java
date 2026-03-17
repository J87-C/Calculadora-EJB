
package SessionBean;

import javax.ejb.Local;

/**
 *
 * @author Lenovo
 */
@Local
public interface calcbeanLocal {

    Integer addition(int a, int b);
    Integer subtract(int a, int b);
    Integer multiply(int a, int b);
    double divide(int a, int b);
    double module(int a, int b);
    Integer square(int a);

}
