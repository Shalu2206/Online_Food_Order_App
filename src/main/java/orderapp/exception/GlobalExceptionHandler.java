package orderapp.exception;

import java.util.NoSuchElementException;
import orderapp.repository.RestaurantRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import orderapp.dto.ResponseStructure;
import orderapp.entity.Restaurant;

@RestControllerAdvice
public class GlobalExceptionHandler extends ResponseEntityExceptionHandler{

    private final RestaurantRepository restaurantRepository;

    GlobalExceptionHandler(RestaurantRepository restaurantRepository) {
        this.restaurantRepository = restaurantRepository;
    }
	
	@ExceptionHandler(NoSuchElementException.class)
	public ResponseEntity<ResponseStructure<String>> noSuchElementException(NoSuchElementException exception){
		ResponseStructure<String> response = new ResponseStructure<String>();
		response.setMessage("Exception created and handled");
		response.setData(exception.getMessage());
		response.setStatusCode(HttpStatus.NOT_FOUND.value());
		return new ResponseEntity<ResponseStructure<String>>(response,HttpStatus.NOT_FOUND);
	}
}
