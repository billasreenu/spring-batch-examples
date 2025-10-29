package com.billa.batch.xml.vo;

import jakarta.xml.bind.annotation.XmlRootElement;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@XmlRootElement(name = "employee")
public class EmployeeItemVO {
	private String id;
	private String firstName;
	private String lastName;
	private String position;
	private String department;

}
