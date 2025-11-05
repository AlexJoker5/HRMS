$(document).ready(function() {
	var searchInput = $('#searchInput');
	var searchResults = $('#searchResults');
	var addButton = $('#addBtn');
	const clearAllBtn = $('#clearAllBtn');
	const searchBox = $('#searchedBox');
	const uploadButton = $('#uploadBtn');
	var accountIds;

	if (accounts != null) {

		searchBox.removeClass("hidden")
		accounts.forEach(account => {
			if (accountIds != null && !accountIds.includes(account.id)) {
				accountIds.push(account.id);
				console.log("Not Null : ", accountIds)
			} else {
				accountIds = [];
				if (!accountIds.includes(account.id)) accountIds.push(account.id);
				console.log("Null : ", accountIds)
			}
			console.log("Account : ", account)
			var buttonItem = $('<button>');
			buttonItem.addClass("px-2 mt-2 ml-2 bg-white rounded-full p-2 inline-flex items-center justify-center text-gray-400 hover:text-gray-500 hover:bg-gray-100 focus:outline-none focus:ring-0 focus:ring-inset focus:ring-indigo-500")
			buttonItem.attr('type', 'button');
			var buttonText = $('<p>').text(account.firstName + ' ' + account.lastName);
			buttonText.addClass("font-semibold text-sm")
			buttonItem.append(buttonText);
			searchBox.append(buttonItem);
		})
		sessionStorage.setItem("selectedAccountIds", JSON.stringify(accountIds));
		clearAllBtn.prop('disabled', false);
		if (page == "Add Departments") clearBtnOnClick()
		else if (page == "Edit Departments") {
			searchInput.prop('required', false);
		}
	}

	clearAllBtn.on('click', clearBtnOnClick)

	function clearBtnOnClick() {
		console.log("Works")
		sessionStorage.removeItem("selectedAccountIds");
		accountIds = [];
		searchBox.empty();
		searchInput.empty();
		clearAllBtn.prop('disabled', true)
	}

	// Perform the search when the user types in the search input
	searchInput.on('input', function() {
		accountIds = JSON.parse(sessionStorage.getItem("selectedAccountIds"))
		if (accountIds == null) accountIds = [];
		console.log("Account Ids : ", accountIds)
		var searchText = searchInput.val().trim();
		searchResults.empty(); // Clear previous results

		var data = {
			"searchText": searchText,
			"accountIds": JSON.stringify(accountIds),
		}

		if (searchText.length > 0) {
			searchResults.removeClass('hidden');
			// Send an AJAX request to the server to fetch search results
			$.ajax({
				type: "GET",
				data: data,
				url: "api/searchAccounts",
				success: function(response) {
					//console.log("Success: ", response);
					response.data.forEach(function(account) {
						var listItem = $('<li>').text(account.firstName + ' ' + account.lastName + ' | ' + account.jobProfileInfo.jobTitle);
						listItem.attr('th:value', account.id);
						listItem.addClass("first:rounded-t-lg last:rounded-b-lg cursor-pointer relative text-white block px-4 py-2 bg-gray-700 border boder-gray-800 hover:bg-gray-100 dark:hover:bg-gray-600 dark:hover:text-white");
						listItem.attr('value', account.id);
						listItem.on('click', function(event) {
							searchInput.val(account.firstName + ' ' + account.lastName + ' | ' + account.jobProfileInfo.jobTitle);
							searchInput.prop('disabled', true);
							addButton.prop('disabled', false);
							var listItemId = event.target.value;
							console.log("list item : ", listItemId)
							addButton.on('click', () => {
								accountIds = JSON.parse(sessionStorage.getItem("selectedAccountIds"))
								console.log("Session get : ", sessionStorage.getItem("selectedAccountIds"))
								addBtnClicked(account, accountIds, listItemId, listItem)

							})
						});

						searchResults.append(listItem);
					});

				},
				error: function(e) {
					console.log("ERROR: ", e);
				}
			});
		} else {
			searchResults.addClass('hidden');
		}
	});

	function addBtnClicked(account, accountIds, listItemId, listItem) {
		console.log("Account before includes : ", accountIds);
		console.log("Account :", account.id);

		if (!listItem.hasClass("selectedAccount")) {
			//addBtnClicked(account, accountIds);
			clearAllBtn.prop('disabled', false)
			if (accountIds != null && !accountIds.includes(listItemId)) {
				accountIds.push(listItemId);
				console.log("Not Null : ", accountIds)

			} else {
				accountIds = [];
				if (!accountIds.includes(listItem)) accountIds.push(listItemId);
				console.log("Null : ", accountIds)
			}

			searchInput.val('');
			searchInput.prop('disabled', false);
			console.log("Account Before Push : ", accountIds)
			sessionStorage.setItem("selectedAccountIds", JSON.stringify(accountIds));
			listItem.addClass("selectedAccount")

			searchBox.removeClass("hidden")
			var buttonItem = $('<button>');
			buttonItem.addClass("px-2 mt-2 ml-2 bg-white rounded-full p-2 inline-flex items-center justify-center text-gray-400 hover:text-gray-500 hover:bg-gray-100 focus:outline-none focus:ring-0 focus:ring-inset focus:ring-indigo-500")
			buttonItem.attr('type', 'button');
			var buttonText = $('<p>').text(account.firstName + ' ' + account.lastName);
			buttonText.addClass("font-semibold text-sm")
			//var buttonIcon = $('<i>');
			//buttonIcon.addClass("bx bx-x bx-sm")
			buttonItem.append(buttonText);
			//buttonItem.append(buttonIcon);
			searchBox.append(buttonItem);

			$.ajax({
				type: "GET",
				data: { accountId: account.id },
				url: "api/saveAccount",
				success: function(response) {
					console.log("response : ", response)
					searchInput.val('');
					searchInput.prop('disabled', false);
					addButton.prop('disabled', true);
				},
				error: function(e) {
					console.log("ERROR: ", e);
				}
			});


		}
	}

	uploadButton.on('click', function() {

		var sessionAccountIds = JSON.parse(sessionStorage.getItem("selectedAccountIds"));
		const departmentName = $('#departmentName').val();
		const headOfDepartment = $('#headOfDepartment').val();
		const assignedProjects = $('#assignedProjects').val();
		console.log("department Name : ", departmentName)
		var data = {
			"accountIds": JSON.stringify(sessionAccountIds),
			"departmentName": JSON.stringify(departmentName),
			"headOfDepartment": JSON.stringify(headOfDepartment),
			"assignedProjects": JSON.stringify(assignedProjects),
		}
		
		if(departmentId != null){
			data.departmentId = JSON.stringify(departmentId)
		}
		
		const csrfToken = $("meta[name='_csrf']").attr("content");
        const csrfHeader = $("meta[name='_csrf_header']").attr("content");
		
		console.log("Data : ", data);
		if (page == "Add Departments") {
			$.ajax({
				type: "POST",
				data: data,
				url: "api/createDepartment",
				beforeSend: function(xhr) {
					xhr.setRequestHeader(csrfHeader, csrfToken);
				},
				success: function(response) {
					console.log("Success: ", response);
					window.location.href = "http://localhost:8080/admin/department";
				},
				error: function(e) {
					console.log("ERROR: ", e);
				}
			})
		} else if (page == "Edit Departments") {
			$.ajax({
				type: "PUT",
				data: data,
				url: "api/updateDepartment",
				beforeSend: function(xhr) {
					xhr.setRequestHeader(csrfHeader, csrfToken);
				},
				success: function(response) {
					console.log("Success: ", response);
					window.location.href = "http://localhost:8080/admin/department";
				},
				error: function(e) {
					console.log("ERROR: ", e);
				}
			})
		}


	})

	$(document).on('click', function(event) {
		// Check if the clicked element is the search input or its parent container
		if (!searchInput.is(event.target) && !searchInput.parent().is(event.target)) {
			// Remove the search results
			searchResults.addClass('hidden');
			searchResults.empty();
		}
	});

});

$(window).on('beforeunload', function() {
	sessionStorage.removeItem("selectedAccountIds");
});
