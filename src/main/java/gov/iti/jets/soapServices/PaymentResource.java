package gov.iti.jets.soapServices;

import gov.iti.jets.dto.Dtos;
import gov.iti.jets.service.PaymentService;
import jakarta.jws.WebParam;
import jakarta.jws.WebResult;
import jakarta.jws.WebService;

import java.util.List;

@WebService(serviceName = "PaymentService", portName = "PaymentPort")
public class PaymentResource extends AbstractCrudSoapService<Dtos.PaymentDto> {

    public PaymentResource() {
        super(PaymentService.getInstance());
    }

    @WebResult(name = "payments")
    public List<Dtos.PaymentDto> getAllPayments() {
        return findAllInternal();
    }

    @WebResult(name = "payment")
    public Dtos.PaymentDto getPaymentById(@WebParam(name = "id") int id) {
        try {
            return findByIdInternal(id);
        } catch (gov.iti.jets.exception.NotFoundException e) {
            throw new RuntimeException(e);
        }
    }

    @WebResult(name = "payment")
    public Dtos.PaymentDto addPayment(@WebParam(name = "payment") Dtos.PaymentDto paymentDto) {
        return createInternal(paymentDto);
    }

    @WebResult(name = "payment")
    public Dtos.PaymentDto updatePayment(
                                         @WebParam(name = "payment") Dtos.PaymentDto paymentDto) {
        try {
            return updateInternal(paymentDto);
        } catch (gov.iti.jets.exception.NotFoundException e) {
            throw new RuntimeException(e);
        }
    }
    @WebResult(name = "deleted")
    public boolean deletePayment(@WebParam(name = "id") int id) {
        return deleteByIdInternal(id);
    }
}
