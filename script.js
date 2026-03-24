let timerInterval = null;
let elapsedSeconds = 0;
let isRunning = false;

const display = document.getElementById("timer-display");
const startBtn = document.getElementById("start-btn");
const pauseBtn = document.getElementById("pause-btn");
const stopBtn = document.getElementById("stop-btn");
const resetBtn = document.getElementById("reset-btn");

function formatTime(seconds) {
    const h = Math.floor(seconds / 3600).toString().padStart(2, "0");
    const m = Math.floor((seconds % 3600) / 60).toString().padStart(2, "0");
    const s = (seconds % 60).toString().padStart(2, "0");
    return `${h}:${m}:${s}`;
}

function updateDisplay() {
    if (display) display.textContent = formatTime(elapsedSeconds);
}

function startTimer() {
    if (isRunning) return;
    isRunning = true;
    timerInterval = setInterval(() => {
        elapsedSeconds++;
        updateDisplay();
    }, 1000);
}

async function pauseTimer() {
    if (!isRunning) return;
    clearInterval(timerInterval);
    isRunning = false;
    await ffSaveLog(elapsedSeconds, true); // update=true means ongoing session
}

async function stopTimer() {
    clearInterval(timerInterval);
    isRunning = false;
    await ffSaveLog(elapsedSeconds, false); // update=false means session ended
    elapsedSeconds = 0;
    updateDisplay();
}

async function resetTimer() {
    if (elapsedSeconds > 0) {
        await ffSaveLog(elapsedSeconds, false);
    }
    clearInterval(timerInterval);
    isRunning = false;
    elapsedSeconds = 0;
    updateDisplay();
}

if (startBtn) startBtn.addEventListener("click", startTimer);
if (pauseBtn) pauseBtn.addEventListener("click", pauseTimer);
if (stopBtn) stopBtn.addEventListener("click", stopTimer);
if (resetBtn) resetBtn.addEventListener("click", resetTimer);

updateDisplay();