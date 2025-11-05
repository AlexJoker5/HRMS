package com.lap.solo.service;

import java.time.LocalDate;
import java.time.Period;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.lap.solo.entity.Account;
import com.lap.solo.entity.employee.Attendance;
import com.lap.solo.entity.employee.ContractInfo;
import com.lap.solo.entity.employee.Department;
import com.lap.solo.entity.employee.PrivateInfo;
import com.lap.solo.entity.employee.JobProfileInfo;
import com.lap.solo.entity.employee.LeaveRequest;
import com.lap.solo.repository.AccountRepository;
import com.lap.solo.repository.employee.AttendanceRepo;
import com.lap.solo.repository.employee.ContractInfoRepository;
import com.lap.solo.repository.employee.PrivateInfoRepository;
import com.lap.solo.repository.employee.JobProfileInfoRepository;

@Service
public class HrmsUserDetailsService implements UserDetailsService {

	private final AccountRepository accountRepo;
	private final ContractInfoRepository contractRepo;
	private final PrivateInfoRepository privateRepo;
	private final JobProfileInfoRepository jobRepo;
	private final AttendanceRepo attRepo;

	public HrmsUserDetailsService(AccountRepository accountRepo, ContractInfoRepository contractRepo,
			PrivateInfoRepository privateRepo, JobProfileInfoRepository jobRepo,
			AttendanceRepo attRepo) {
		super();
		this.accountRepo = accountRepo;
		this.contractRepo = contractRepo;
		this.privateRepo = privateRepo;
		this.jobRepo = jobRepo;
		this.attRepo = attRepo;
	}

	@Override
	public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
		return accountRepo.findByEmail(email)
				.map(a -> new User(a.getEmail(), a.getPassword(),
						Arrays.asList(new SimpleGrantedAuthority("ROLE_".concat(a.getRole().toString())))))
				.orElseThrow(() -> new UsernameNotFoundException("There is no user with this email."));
	}

	public void saveAll(Account account, PrivateInfo privateInfo, JobProfileInfo jobProfile, ContractInfo contractInfo) {
		Account savedAccount = accountRepo.save(account);
		privateInfo.setAccount(savedAccount);
		jobProfile.setAccount(savedAccount);
		contractInfo.setAccount(savedAccount);
		privateRepo.save(privateInfo);
		jobRepo.save(jobProfile);
		contractRepo.save(contractInfo);
	}
	
	@Transactional
	public void updateAll(Account account, PrivateInfo privateInfo, JobProfileInfo jobProfile, ContractInfo contractInfo) {
		//Account oldAccount = accountRepo.getReferenceById(id);
		
		Account updatedAccount = accountRepo.save(account);
		
		
//		privateInfo.setAccount(savedAccount);
//		jobProfile.setAccount(savedAccount);
//		contractInfo.setAccount(savedAccount);
		privateRepo.save(privateInfo);
		jobRepo.save(jobProfile);
		contractRepo.save(contractInfo);
	}

	public void delete(Account account, ContractInfo contractInfo, PrivateInfo privateInfo, JobProfileInfo jobProfile) {
		accountRepo.delete(account);
		contractRepo.delete(contractInfo);
		privateRepo.delete(privateInfo);
		jobRepo.delete(jobProfile);
	}

	public Account findAccountByID(long id) {
		return accountRepo.findById(id).get();
	}

	public List<Account> findAllAccount() {
		return accountRepo.findAll();
	}
	
	public List<Account> findAllAccount(List<Long> ids) {
		return accountRepo.findAllByIdIn(ids);
	}

	public List<Long> findAllAccountId() {
		return accountRepo.findAll().stream().map(Account::getId).collect(Collectors.toList());
	}
	
	public List<Account> searchByFullNameContainsKeyword(String searchText) {
		return accountRepo.findByFullNameContainsKeyword(searchText)
				.stream().filter(acc->acc.getDepartment() == null)
				.collect(Collectors.toList());
	}
	
	public List<Account> searchByFullNameContainsKeyword(String keyword, List<Account> selectedAccounts) {
	    List<Account> accounts = accountRepo.findByFullNameContainsKeyword(keyword)
	    		.stream().filter(acc->acc.getDepartment() == null)
				.collect(Collectors.toList());
	    accounts.removeAll(selectedAccounts);
	    return accounts;
	}

	public void save(Account account) {
		accountRepo.save(account);
	}

	public int calculateAge(String birthDate) {
		LocalDate currentDate = LocalDate.now();
		DateTimeFormatter format = DateTimeFormatter.ofPattern("dd/MM/yyyy");
		LocalDate formattedBirthDate = LocalDate.parse(birthDate, format);
		Period period = Period.between(formattedBirthDate, currentDate);
		return period.getYears();
	}
	
	public Page<Account> findPaginated(int pageNo, int pageSize, String keyword){
		Pageable pageable = PageRequest.of(pageNo - 1, pageSize);
		if(keyword != null) return accountRepo.findAll(keyword,pageable);
		return accountRepo.findAll(pageable);
	}

	public Account findAccountByEmail(String email) {
		return accountRepo.findAccountByEmail(email);
	}

	public void saveAccount(Account account, PrivateInfo privateInfo, JobProfileInfo jobProfile, ContractInfo contractInfo) {
		//account.setPrivateInfo(privateInfo);
		privateInfo.setAccount(account);
		jobProfile.setAccount(account);
		contractInfo.setAccount(account);
		accountRepo.save(account);		
		privateRepo.save(privateInfo);
		jobRepo.save(jobProfile);
		contractRepo.save(contractInfo);
	}

	public void deleteAccounts(List<Account> accounts) {
		for (Account account : accounts) {
			
	        PrivateInfo privateInfo = account.getPrivateInfo();
	        JobProfileInfo jobProfileInfo = account.getJobProfileInfo();
	        ContractInfo contractInfo = account.getContractInfo();
	        List<Attendance> attendances = account.getAttendance();
	        Department department = account.getDepartment();
	        
	        System.out.println("Private Info : " + privateInfo);
	        System.out.println("Job Profile Info: " + jobProfileInfo);
	        System.out.println("Contract Info : " + contractInfo);
	        System.out.println("Attendances Info : " + attendances);
	        System.out.println("Department Info : " + department);
	        System.out.println("Account Info : " + account);

	        department.getAccounts().remove(account);

	        account.setPrivateInfo(null);
	        account.setJobProfileInfo(null);
	        account.setContractInfo(null);
	        account.getAttendance().clear();

	        if(privateInfo != null) privateRepo.delete(privateInfo);
	        if(jobProfileInfo != null) jobRepo.delete(jobProfileInfo);
	        if(contractInfo != null) contractRepo.delete(contractInfo);
	        if(attendances != null) attRepo.deleteAll(attendances);

	        accountRepo.delete(account);
	    }
	}

	public List<Account> findAccountsWithDepartment(Optional<Department> department) {
		return accountRepo.findByDepartment(department);
	}

}
