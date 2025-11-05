
//Countries API
const apiUrl = "https://restcountries.com/v3.1/all"
fetch(apiUrl)
	.then(response => response.json())
	.then(data => {
		// Step 3: Parse the response and extract country names
		const countryNames = data.map(country => country.name.common);
		countryNames.sort();
		//console.log("Country Name : ",countryNames)
		//console.log("Type : ", typeof countryNames)

		// Step 4: Generate the dropdown button
		const countrySelect = document.getElementById("nationality");

		countryNames.forEach(countryName => {
			const item = document.createElement('option');
			item.value = countryName;
			item.text = countryName;
			if(countryName == nationality) item.selected = true;
			countrySelect.appendChild(item);
			//console.log("Item : ",item)
			item.addEventListener("click", () => {
				item.selected
			});
		});

	})
	.catch(error => {
		console.log('Error:', error);
	});

//Marital Status
const maritalStatus = document.getElementById("maritalStatus");
maritalStatus.addEventListener("change", () => notSingle())

function notSingle() {
	console.log("No")

	const numberOfChildren = document.getElementById("noc_group");
	if (maritalStatus.value == "Single" || maritalStatus.value == "Choose Your Marital Status") {
		numberOfChildren.classList.add("hidden");
	} else {
		numberOfChildren.classList.remove("hidden")
	}
}
notSingle()
//Degree
const certificateLevel = document.getElementById("certificateLevel")
certificateLevel.addEventListener("change", () => isHighSchool())
function isHighSchool() {
	const fieldOfStudy = document.getElementById("fos_group");
	if (certificateLevel.value == "High School") {
		fieldOfStudy.classList.add("hidden");
	} else {
		fieldOfStudy.classList.remove("hidden");
	}
}





