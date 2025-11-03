package in.sunny.service;

import in.sunny.dto.DashboardResponseDto;
import in.sunny.entities.Counsellor;

public interface CounsellorService {

	public Counsellor login(String email, String pwd);

	public boolean register(Counsellor counsellor);

	public DashboardResponseDto getDashboardInfo(Integer counsellorId);

}