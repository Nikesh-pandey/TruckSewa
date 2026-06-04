package TruckSewa.controller;

import TruckSewa.dto.request.customer.ShipmentRequestDto;
import TruckSewa.dto.response.customer.CustomerQuoteResponse;
import TruckSewa.dto.response.customer.ShipmentResponseDto;
import TruckSewa.service.customer.CustomerBookingService;
import TruckSewa.service.customer.CustomerShipmentService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping("/api/v1/customer")
@RestController
@AllArgsConstructor
public class CustomerController {
    private final CustomerShipmentService customerShipmentService;

    @PostMapping("/post-shipment")
    public ResponseEntity<ShipmentResponseDto> postMyShipment(@RequestBody ShipmentRequestDto shipmentRequestDto){
        return new ResponseEntity<>(customerShipmentService.postShipmentRequest(shipmentRequestDto), HttpStatus.OK);

    }

    @GetMapping("/my-shipments")
    public ResponseEntity<List<ShipmentResponseDto>> getMyShipments(){
        return  new ResponseEntity<>(customerShipmentService.getMyshipment(),HttpStatus.OK);


    }
    private final CustomerBookingService customerBookingService;

    @GetMapping("/my-quotes")
    public ResponseEntity<List<CustomerQuoteResponse>> getMyQuotes() {
        return ResponseEntity.ok(customerBookingService.getMyQuotes());
    }

    @PutMapping("/accept-quote/{bookingId}")
    public ResponseEntity<String> acceptQuote(@PathVariable Long bookingId) {
        return ResponseEntity.ok(customerBookingService.acceptQuote(bookingId));
    }

    @PutMapping("/reject-quote/{bookingId}")
    public ResponseEntity<String> rejectQuote(@PathVariable Long bookingId) {
        return ResponseEntity.ok(customerBookingService.rejectQuote(bookingId));
    }

    @PutMapping("/confirm-delivery/{bookingId}")
    public ResponseEntity<String> confirmDelivery(@PathVariable Long bookingId) {
        return ResponseEntity.ok(customerBookingService.confirmDelivery(bookingId));
    }


}
