

const checkboxAll = document.getElementById('checkbox-all');
const checkboxes = document.querySelectorAll('#checkbox');
const deleteBtn = document.getElementById('deleteBtn');

let checkedBoxes = [];

checkboxAll.addEventListener('change', function() {
	checkboxes.forEach(checkbox => {
		checkbox.checked = this.checked;
		if (checkboxAll.checked) {
			console.log("Check Box Value : ", checkbox.value)
			if(!checkedBoxes.includes(checkbox.value)){
				checkedBoxes.push(checkbox.value)
			}
		} else {
			checkedBoxes.pop(checkbox.value)
		}
	});
	console.log("checkbox array : ", checkedBoxes)
});


function checkBoxesChecked() {
	checkboxes.forEach(checkbox => {
		checkbox.addEventListener('change', function() {
			const checkboxValue = this.value;
			if (this.checked) {
				// Individual checkbox is checked, retrieve its value
				console.log("checkbox value : ", checkboxValue)
				checkedBoxes.push(checkboxValue)
			} else {
				const index = checkedBoxes.indexOf(checkboxValue);
				checkedBoxes.splice(index, 1);
			}
			console.log("checkbox array : ", checkedBoxes)
		});
	});
}

checkBoxesChecked()

deleteBtn.addEventListener('click', function() {
	console.log("Before delete, checkbox array : ", checkedBoxes)
	if (checkedBoxes != null) {
		const data = {
			checkBoxes: JSON.stringify(checkedBoxes),
		}
		const csrfToken = $("meta[name='_csrf']").attr("content");
        const csrfHeader = $("meta[name='_csrf_header']").attr("content");
		$.ajax({
			type: "DELETE",
			data: data,
			url: "api/deleteDepartments",
			beforeSend: function(xhr) {
                xhr.setRequestHeader(csrfHeader, csrfToken);
            },
			success: function(response) {
				console.log("Response : ", response);
				window.location.href = "http://localhost:8080/admin/department";
			},
			error: function(e) {
				console.log("ERROR: ", e);
			}
		});
	}
})



