package gov.iti.jets.soapServices;

import gov.iti.jets.dto.Dtos;
import gov.iti.jets.service.StaffService;
import jakarta.jws.WebParam;
import jakarta.jws.WebResult;
import jakarta.jws.WebService;

import java.util.List;

@WebService(serviceName = "StaffService", portName = "StaffPort")
public class StaffResource extends AbstractCrudSoapService<Dtos.StaffDto> {

    public StaffResource() {
        super(StaffService.getInstance());
    }

    @WebResult(name = "staffMembers")
    public List<Dtos.StaffDto> getAllStaff() {
        return findAllInternal();
    }

    @WebResult(name = "staff")
    public Dtos.StaffDto getStaffById(@WebParam(name = "id") int id) {
        try {
            return findByIdInternal(id);
        } catch (gov.iti.jets.exception.NotFoundException e) {
            throw new RuntimeException(e);
        }
    }

    @WebResult(name = "staff")
    public Dtos.StaffDto addStaff(@WebParam(name = "staff") Dtos.StaffDto staffDto) {
        return createInternal(staffDto);
    }

    @WebResult(name = "staff")
    public Dtos.StaffDto updateStaff(@WebParam(name = "id") int id,
                                     @WebParam(name = "staff") Dtos.StaffDto staffDto) {
        try {
            return updateInternal(staffDto);
        } catch (gov.iti.jets.exception.NotFoundException e) {
            throw new RuntimeException(e);
        }
    }
    @WebResult(name = "deleted")
    public boolean deleteStaff(@WebParam(name = "id") int id) {
        return deleteByIdInternal(id);
    }
    @WebResult(name="Staff")
    public List<Dtos.StaffDto> getStaffByName(@WebParam(name="name") String name) {
        return StaffService.getInstance().getStaffByName(name);
    }

    @WebResult(name="Address")
    public Dtos.AddressDto getStaffAddress(@WebParam(name="id") int id) {
        return StaffService.getInstance().getStaffAddress(id);
    }

    @WebResult(name="ActiveStaff")
    public long getNumberActiveStaff() {
        return StaffService.getInstance().getActiveStaffCount();
    }

    @WebResult(name="InActiveStaff")
    public long getNumberInActiveStaff() {
        return StaffService.getInstance().getInactiveStaffCount();
    }
}
