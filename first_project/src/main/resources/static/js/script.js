
const slider = document.querySelector(".train-slider");
const track = document.querySelector(".train-track");

// Left / Right buttons
document.querySelector(".left-btn").onclick = () => {
    track.style.animationPlayState = "paused";
    slider.scrollLeft -= 300;
};

document.querySelector(".right-btn").onclick = () => {
    track.style.animationPlayState = "paused";
    slider.scrollLeft += 300;
};

// Auto resume after 3 seconds
let timer;
document.querySelectorAll(".train-btn").forEach(btn => {
    btn.addEventListener("click", () => {
        clearTimeout(timer);
        timer = setTimeout(() => {
            track.style.animationPlayState = "running";
        }, 3000);
    });
});

