
document.addEventListener('DOMContentLoaded', function() {
	var leaveTypeSelect = document.getElementById('leaveType');
	leaveTypeSelect.addEventListener('mousedown', function(event) {
		event.preventDefault();
	});
	leaveTypeSelect.addEventListener('keydown', function(event) {
		event.preventDefault();
	});
});