package com.flatwise.payment;
import com.flatwise.booking.*; import org.springframework.beans.factory.annotation.Value; import org.springframework.http.HttpStatus; import org.springframework.transaction.annotation.Transactional; import org.springframework.web.bind.annotation.*; import org.springframework.web.server.ResponseStatusException; import java.util.Map;
@RestController @RequestMapping("/api/payments") public class DemoPaymentController {
 private final BookingRepository repo; @Value("${app.demo-payments.enabled:false}") private boolean enabled; public DemoPaymentController(BookingRepository r){repo=r;}
 public record Result(String reference,String bookingStatus,String paymentStatus,String message){}
 @PostMapping("/demo-success") @Transactional public Result success(@RequestBody Map<String,String> body){return update(body,true);}
 @PostMapping("/demo-failure") @Transactional public Result failure(@RequestBody Map<String,String> body){return update(body,false);}
 private Result update(Map<String,String> body,boolean success){if(!enabled)throw new ResponseStatusException(HttpStatus.NOT_FOUND,"Demo payments disabled.");String ref=body.get("reference");if(ref==null)throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"Booking reference required.");var b=repo.findByReference(ref).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"Booking not found."));if(!"PENDING_PAYMENT".equals(b.getBookingStatus()))throw new ResponseStatusException(HttpStatus.CONFLICT,"Booking is not awaiting payment.");if(success)b.demoPaid();else b.demoFailed();return new Result(ref,b.getBookingStatus(),b.getPaymentStatus(),"DEMO ONLY: no money was collected.");}
}
