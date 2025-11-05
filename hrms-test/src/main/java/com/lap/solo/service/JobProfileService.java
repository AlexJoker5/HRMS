package com.lap.solo.service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.lap.solo.entity.Account;
import com.lap.solo.entity.employee.JobProfileInfo;
import com.lap.solo.entity.employee.PrivateInfo;
import com.lap.solo.repository.AccountRepository;
import com.lap.solo.repository.employee.ContractInfoRepository;
import com.lap.solo.repository.employee.DepartmentRepo;
import com.lap.solo.repository.employee.JobProfileInfoRepository;
import com.lap.solo.repository.employee.PrivateInfoRepository;

@Service
public class JobProfileService {

	private final AccountRepository accountRepo;
	private final ContractInfoRepository contractRepo;
	private final PrivateInfoRepository privateRepo;
	private final JobProfileInfoRepository jobRepo;
	private final DepartmentRepo departmentRepo;

	public JobProfileService(AccountRepository accountRepo, ContractInfoRepository contractRepo,
			PrivateInfoRepository privateRepo, JobProfileInfoRepository jobRepo, DepartmentRepo departmentRepo) {
		super();
		this.accountRepo = accountRepo;
		this.contractRepo = contractRepo;
		this.privateRepo = privateRepo;
		this.jobRepo = jobRepo;
		this.departmentRepo = departmentRepo;
	}

	public List<Account> findAllAccountByJob() {
		return jobRepo.findAll().stream().map(JobProfileInfo::getAccount).collect(Collectors.toList());
	}

	public List<String> findAllJobTitle() {
		return jobRepo.findAll().stream().map(JobProfileInfo::getJobTitle).collect(Collectors.toList());
	}

//	public List<String> findFullNameAndJobTitle(){
//		
//	}

	public List<Account> findAccountsByFullName(String searchText, List<Account> originalaccounts,
			List<Account> selectedAccounts) {
		System.out.println("Search Text " + searchText);

		for (Account acc : originalaccounts) {
			String fullName = acc.getFirstName().join(" ", acc.getLastName()).toLowerCase();
			if (fullName.contains(searchText)) {
				originalaccounts.remove(acc);
			}
		}
		List<Account> filteredAccounts = originalaccounts.stream()
				.filter(account -> selectedAccounts.stream().noneMatch(
						selectedAccount -> selectedAccount != null && account.getId().equals(selectedAccount.getId())))
				.collect(Collectors.toList());
		return filteredAccounts;
	}

	public List<Account> findAccountsByFullName(String searchText, List<Account> originalaccounts) {
		System.out.println("Search Text " + searchText);

		for (Account acc : originalaccounts) {
			String fullName = acc.getFirstName().join(" ", acc.getLastName()).toLowerCase();
			if (fullName.contains(searchText)) {
				originalaccounts.remove(acc);
			}
		}
		return originalaccounts;
	}

	public List<String> findAllJobTitleById(List<Long> ids) {
		return jobRepo.findAllById(ids).stream().map(JobProfileInfo::getJobTitle).collect(Collectors.toList());
	}

	public List<JobProfileInfo> findAll() {
		return jobRepo.findAll();
	}
	
	public JobProfileInfo findByAccountId(Long id) {
		return jobRepo.findByAccountId(id);
	}

}
