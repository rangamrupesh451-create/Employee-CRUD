package in.rupesh.Employee_CRUD.mapper;

import ch.qos.logback.core.model.ComponentModel;
import in.rupesh.Employee_CRUD.dto.EmployeeRequestDto;
import in.rupesh.Employee_CRUD.dto.EmployeeResponseDto;
import in.rupesh.Employee_CRUD.entity.Employee;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

@Mapper(componentModel =  "spring" )
public interface EmployeeMapper {
    Employee toEntity(EmployeeRequestDto employeeRequestDto);
    EmployeeResponseDto toResponseDto(Employee employee);
    void updateEmployee(EmployeeRequestDto dto,@MappingTarget Employee entity);
}
