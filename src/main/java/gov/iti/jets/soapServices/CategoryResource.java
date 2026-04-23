package gov.iti.jets.soapServices;

import gov.iti.jets.dto.Dtos;
import gov.iti.jets.service.CategoryService;
import jakarta.jws.WebParam;
import jakarta.jws.WebResult;
import jakarta.jws.WebService;

import java.util.List;

@WebService(serviceName = "CategoryService", portName = "CategoryPort")
public class CategoryResource extends AbstractCrudSoapService<Dtos.CategoryDto> {

    public CategoryResource() {
        super(CategoryService.getInstance());
    }

    @WebResult(name = "categories")
    public List<Dtos.CategoryDto> getAllCategories() {
        return findAllInternal();
    }

    @WebResult(name = "category")
    public Dtos.CategoryDto getCategoryById(@WebParam(name = "id") int id) {
        try {
            return findByIdInternal(id);
        } catch (gov.iti.jets.exception.NotFoundException e) {
            throw new RuntimeException(e);
        }
    }

    @WebResult(name = "category")
    public Dtos.CategoryDto addCategory(@WebParam(name = "category") Dtos.CategoryDto categoryDto) {
        return createInternal(categoryDto);
    }

    @WebResult(name = "category")
    public Dtos.CategoryDto updateCategory(@WebParam(name = "category") Dtos.CategoryDto categoryDto) {
        try {
            return updateInternal(categoryDto);
        } catch (gov.iti.jets.exception.NotFoundException e) {
            throw new RuntimeException(e);
        }
    }
    @WebResult(name = "deleted")
    public boolean deleteCategory(@WebParam(name = "id") int id) {
        return deleteByIdInternal(id);
    }
    @WebResult(name="Categories")
    public List<Dtos.CategoryDto> searchCategoriesByName(@WebParam(name = "name") String name) {
        return CategoryService.getInstance().searchByName(name);
    }

    @WebResult(name="Films")
    public List<Dtos.FilmDto> getFilmsByCategoryId(@WebParam(name = "id") int id) {
        return CategoryService.getInstance().getFilmsByCategoryId(id);
    }

}
