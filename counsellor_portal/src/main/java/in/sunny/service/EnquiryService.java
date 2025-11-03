package in.sunny.service;

import java.util.List;

import in.sunny.dto.EnqFilterRequestDto;
import in.sunny.dto.EnquiryDto;
import in.sunny.entities.Course;
import in.sunny.entities.Enquiry;

public interface EnquiryService {
	
	public List<Course> getCourses();

	public boolean insertEnquiry(EnquiryDto enquiryDto, Integer counsellorId);

	public List<Enquiry> getAllEnquiries(Integer counsellorId);

	public List<Enquiry> getEnquiriesWithFilter(EnqFilterRequestDto filterDto, Integer counsellorId);

	public Enquiry getEnquiry(Integer enqId);

	public boolean updateEnquiry(EnquiryDto enquiry);

}