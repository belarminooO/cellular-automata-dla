<a id="readme-top"></a>

<!-- PROJECT HEADER -->
<div align="center">
  <h3 align="center">Cellular Automata & Fractal Growth</h3>

  <p align="center">
    A musical, multicolour Game of Life and a Diffusion-Limited Aggregation simulator
    <br />
    <a href="#about-the-project"><strong>Explore the Documentation »</strong></a>
    <br />
    <br />
    <a href="https://github.com/belarminooO/cellular-automata-dla/issues">Report Bug</a>
    ·
    <a href="https://github.com/belarminooO/cellular-automata-dla/issues">Request Feature</a>
  </p>
</div>

<!-- TABLE OF CONTENTS -->
<details>
  <summary>Table of Contents</summary>
  <ol>
    <li>
      <a href="#about-the-project">About The Project</a>
      <ul>
        <li><a href="#built-with">Built With</a></li>
        <li><a href="#features--key-highlights">Features & Key Highlights</a></li>
      </ul>
    </li>
    <li><a href="#how-it-works">How It Works</a></li>
    <li><a href="#lessons-learned">Lessons Learned</a></li>
    <li>
      <a href="#getting-started">Getting Started</a>
      <ul>
        <li><a href="#prerequisites">Prerequisites</a></li>
        <li><a href="#installation--running-locally">Installation & Running Locally</a></li>
      </ul>
    </li>
    <li><a href="#usage">Usage</a></li>
    <li><a href="#contact">Contact</a></li>
    <li><a href="#acknowledgments">Acknowledgments</a></li>
  </ol>
</details>

---

<!-- ABOUT THE PROJECT -->
## About The Project

<div align="center">
  <a href="preview/dla.mp4"><img src="preview/dla.gif" alt="Diffusion-Limited Aggregation demo" width="800"></a>
  <br>
  <a href="preview/dla.mp4">Click here to watch/download the video demo »</a>
</div>

This repository contains **Cellular Automata & Fractal Growth**, an academic project developed from scratch in **2024** for the *Modelling and Simulation of Natural Systems (Modelação e Simulação de Sistemas Naturais)* course at **[ISEL (Instituto Superior de Engenharia de Lisboa)](https://www.isel.pt/)**, in collaboration with **Tiago Chinita**.

The primary goal of this project is to show how simple local rules create complex global patterns.

> [!NOTE]
> The project was revised after the course: it runs on any computer, has more controls and includes automated tests.

<p align="right">(<a href="#readme-top">back to top</a>)</p>

---

### Built With

![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Processing](https://img.shields.io/badge/Processing-006699?style=for-the-badge&logo=processingfoundation&logoColor=white)

<p align="right">(<a href="#readme-top">back to top</a>)</p>

---

### Features & Key Highlights

**Game of Life:** a 50 x 50 grid that wraps around the edges. New cells take the most common colour around them, and births play MIDI notes.

<div align="center">
  <a href="preview/game-of-life.mp4"><img src="preview/game-of-life.gif" alt="Game of Life demo" width="800"></a>
  <br>
  <a href="preview/game-of-life.mp4">Click here to watch/download the video demo »</a>
</div>

**Diffusion-Limited Aggregation:** 200 particles walk at random and stick to the structure they touch, which grows into a fractal. Each particle that sticks is replaced by a new one.

<p align="right">(<a href="#readme-top">back to top</a>)</p>

---

<!-- HOW IT WORKS -->
## How It Works

```mermaid
flowchart LR
    subgraph Game of Life
    A[Count 8 neighbours] --> B{Alive?}
    B -- yes --> C[Survives with 2 or 3]
    B -- no --> D[Born with 3 or 6]
    end
    subgraph DLA
    E[Random step] --> F{Touches the structure?}
    F -- no --> E
    F -- yes --> G[Sticks, with the chosen probability]
    end
```

Birth with six neighbours is an extension of the classic rules, known as HighLife.

<p align="right">(<a href="#readme-top">back to top</a>)</p>

---

<!-- LESSONS LEARNED -->
## Lessons Learned

* **Two-step updates:** the next generation must be calculated before any cell changes.
* **Emergence:** a branched structure appears with no rule that describes it.
* **Probability as a control:** a lower stickiness lets particles go deeper and makes the structure denser.

<p align="right">(<a href="#readme-top">back to top</a>)</p>

---

<!-- GETTING STARTED -->
## Getting Started

### Prerequisites

* JDK 17 or later. The Processing library is included.

### Installation & Running Locally

1. Clone the repository
   ```bash
   git clone https://github.com/belarminooO/cellular-automata-dla.git
   cd cellular-automata-dla
   ```
2. Open one of the simulations
   ```bash
   cd Codigo
   ./run.sh
   ./run.sh gol
   ```
3. Run the tests
   ```bash
   ./run.sh test
   ```

<p align="right">(<a href="#readme-top">back to top</a>)</p>

---

<!-- USAGE -->
## Usage

| Simulation | Key | Action |
| --- | --- | --- |
| Game of Life | Click | Change a cell |
| Game of Life | Space / `N` | Pause / next generation |
| Game of Life | `R` / `F` / `C` | Random grid / load from file / clear |
| DLA | Space | Restart |
| DLA | `+` / `-` | Change the simulation speed |
| DLA | `M` / `L` | Increase / decrease the stickiness |

<p align="right">(<a href="#readme-top">back to top</a>)</p>

---

<!-- CONTACT -->
## Contact

Belarmino Sacate - [LinkedIn Profile](https://www.linkedin.com/in/belarmino-sacate-1b830037b/) - [GitHub Profile](https://github.com/belarminooO)

Project Link: [https://github.com/belarminooO/cellular-automata-dla](https://github.com/belarminooO/cellular-automata-dla)

<p align="right">(<a href="#readme-top">back to top</a>)</p>

---

<!-- ACKNOWLEDGMENTS -->
## Acknowledgments

* [ISEL (Instituto Superior de Engenharia de Lisboa)](https://www.isel.pt/)
* [Processing](https://processing.org/)
* [Conway's Game of Life](https://en.wikipedia.org/wiki/Conway%27s_Game_of_Life)

<p align="right">(<a href="#readme-top">back to top</a>)</p>
