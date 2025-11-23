const canvas = document.getElementById('penetrationCanvas');
const ctx = canvas.getContext('2d');

function drawEllipse(x, y, width, height) {
    ctx.beginPath();
    ctx.ellipse(x, y, width, height, 0, 0, 2 * Math.PI);
    ctx.stroke();
}

// Пример: эллипс в центре
drawEllipse(300, 200, 100, 50);