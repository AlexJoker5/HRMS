window.onload = function() {
	const sidebar = document.querySelector(".sidebar");
	const closeBtn = document.querySelector("#btn");
	const logoutLogo = document.getElementById("logoutLogo");
	const checkInBtn = document.getElementById("checkInBtn");
	const checkedInBtn = document.getElementById("checkedInBtn");
	const checkedQuestion = document.getElementById("checkedQuestion");
	const stopTimeIntervalBtns = document.querySelectorAll(".stopTimeInterval");
	const checkedOutBtn = document.getElementById("checkedOutBtn");
	const leaveDropdown = document.getElementById("leaveDropdown")
	const leaveDropdownList = document.getElementById("leaveDropdownList")
	const modal = document.getElementById("popup-modal");

	leaveDropdown.addEventListener("click", function(event) {
		event.preventDefault();
		if (sidebar.classList.contains("open")) {
			leaveDropdownList.classList.toggle("hidden");
		}
	})

	var intervalID;
	if (checkInBtn) {
		checkInBtn.addEventListener("click", () => {
			if (!intervalID) {
				console.log("Clicked")
				intervalID = setInterval(updateDateTime, 1000);
				console.log("INterval", intervalID)
			}
		})
	}

	function stopInterval() {
		clearInterval(intervalID);
		intervalID = null;
	}

	if (stopTimeIntervalBtns) {
		stopTimeIntervalBtns.forEach((stopTimeBtn) => {
			stopTimeBtn.addEventListener("click", () => {
				console.log("stopTimeBtn")
				stopInterval();
			})
		})
	}


	document.body.addEventListener('click', function() {
		if (modal.classList.contains('hidden')) {
			stopInterval();
		}
	});



	function updateDateTime() {

		const currentDateTime = new Date();
		const year = currentDateTime.getFullYear();
		const month = String(currentDateTime.getMonth() + 1).padStart(2, '0');
		const day = String(currentDateTime.getDate()).padStart(2, '0');
		const hours = String(currentDateTime.getHours()).padStart(2, '0');
		const minutes = String(currentDateTime.getMinutes()).padStart(2, '0');
		const seconds = String(currentDateTime.getSeconds()).padStart(2, '0');
		const formattedDateTime = `${year}-${month}-${day} ${hours}:${minutes}:${seconds}`;
		checkedQuestion.innerHTML = `Are you going to check in now?<br>${formattedDateTime}`;
		console.log("Time : ", formattedDateTime)

		if (checkedInBtn) {
			console.log("BEfore clicked")
			checkedInBtn.addEventListener('click', () => {
				console.log("BEfore interval")
				console.log("Interval", intervalID)
				if (intervalID) {
					console.log("CheckedInBtn")
					stopInterval()
					addCheckInTime(formattedDateTime).then(() => {
						window.location.href = "http://localhost:8080/home";
					})

				}
			});
		} else if (checkedOutBtn) {
			checkedOutBtn.addEventListener('click', () => {
				console.log("Out Btn Clicked")
				if (intervalID) {
					stopInterval()
					addCheckOutTime(formattedDateTime).then(() => {
						window.location.href = "http://localhost:8080/home";
					})
					console.log("CheckedOutBtn")
				}
			});
		}

	}

	async function addCheckInTime(dateTime) {

		var data = {
			id: JSON.stringify(id),
			dateTime: JSON.stringify(dateTime),
		}
		console.log("Data : ", data);
		const csrfToken = $("meta[name='_csrf']").attr("content");
		const csrfHeader = $("meta[name='_csrf_header']").attr("content");
		$.ajax({
			type: "POST",
			data: data,
			url: "/api/checkInTime",
			beforeSend: function(xhr) {
				xhr.setRequestHeader(csrfHeader, csrfToken);
			},
			success: function(response) {
				console.log("Check In Response : ", response);
			},
			error: function(e) {
				console.log("ERROR: ", e);
			}
		})
	}


	async function addCheckOutTime(dateTime) {
		var data = {
			id: id,
			dateTime: JSON.stringify(dateTime),
		}
		console.log("data : ", data)
		const csrfToken = $("meta[name='_csrf']").attr("content");
		const csrfHeader = $("meta[name='_csrf_header']").attr("content");
		$.ajax({
			type: "POST",
			data: data,
			url: "/api/checkOutTime",
			beforeSend: function(xhr) {
				xhr.setRequestHeader(csrfHeader, csrfToken);
			},
			success: function(response) {
				console.log("Check Out Response : ", response);
			},
			error: function(e) {
				console.log("ERROR: ", e);
			}
		})

	}

	closeBtn.addEventListener("click", function() {
		sidebar.classList.toggle("open")
		menuBtnChange()
	})


	function menuBtnChange() {

		if (sidebar.classList.contains("open")) {
			closeBtn.classList.replace("bx-menu", "bx-menu-alt-right")
			if (logoutLogo != null) logoutLogo.classList.remove("ml-2");

		} else {
			closeBtn.classList.replace("bx-menu-alt-right", "bx-menu")
			if (logoutLogo != null) logoutLogo.classList.add("ml-2");
		}
	}

}