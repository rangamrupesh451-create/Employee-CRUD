package in.rupesh.Employee_CRUD.controller;

import in.rupesh.Employee_CRUD.dto.EmployeeRequestDto;
import in.rupesh.Employee_CRUD.dto.EmployeeResponseDto;
import in.rupesh.Employee_CRUD.service.EmployeeService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/Employees")
public class EmployeeController {
   private final EmployeeService service;
    public EmployeeController(EmployeeService service) {
        this.service = service;
    }
    @PostMapping
    public EmployeeResponseDto create(@RequestBody EmployeeRequestDto dto)
    {
        return service.create(dto);
    }
    @GetMapping
    public List<EmployeeResponseDto> getAll()
    {
        return service.readAll();
    }
    @GetMapping("/{id}")
    public EmployeeResponseDto getBYId(@PathVariable int id){

            return service.readById(id);
    }
    @PutMapping("/{id}")
    public EmployeeResponseDto update( @RequestBody EmployeeRequestDto employeeRequestDto,@PathVariable int id){
        return service.update(id,employeeRequestDto);
    }
    @DeleteMapping("/{id}")
    public void delete(@PathVariable int id)
    {
         service.delete(id);
    }


}
