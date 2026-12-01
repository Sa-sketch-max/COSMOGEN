








<div align="center">

# C O S M O G E N

### A Real-Time 3D Stellar Dynamics Engine

*From fundamental equations to evolving cosmic systems.*

![Java](https://img.shields.io/badge/Java-21-orange?style=for-the-badge)
![LWJGL](https://img.shields.io/badge/LWJGL-3-blue?style=for-the-badge)
![OpenGL](https://img.shields.io/badge/OpenGL-3.3-5586A4?style=for-the-badge&logo=opengl)
![GLSL](https://img.shields.io/badge/GLSL-Shaders-purple?style=for-the-badge)
![Maven](https://img.shields.io/badge/Maven-Build-C71A36?style=for-the-badge&logo=apachemaven)

<br>

<!-- UPLOAD YOUR BEST CINEMATIC SCREENSHOT HERE -->

<img width="1567" height="876" alt="Screenshot 2026-12-02 031637" src="https://github.com/user-attachments/assets/211aafad-204a-4318-ab07-b3a4c7273655" alt="COSMOGEN Stellar Dynamics Engine"/>

<br>

**Gravity. Motion. Chaos. Emergence.**

[Overview](#overview) · [Demo](#demonstration) · [Features](#core-features) · [Architecture](#system-architecture) · [Physics](#physics-engine) · [Getting Started](#getting-started)

</div>

---

## Overview

COSMOGEN is a real-time, three-dimensional stellar dynamics engine built from scratch using Java, LWJGL and OpenGL.

The project explores how fundamental gravitational interactions can produce complex cosmic behaviour, from stable orbital structures to chaotic stellar encounters and celestial mergers.

Rather than relying on an existing game engine, COSMOGEN implements its own rendering pipeline, gravitational physics, procedural geometry, particle simulation, collision detection and simulation timing.

Every orbit, interaction and collision emerges from mathematical calculations rather than predetermined animations.

> The objective of COSMOGEN is to explore the intersection of computational physics, computer graphics and software engineering.

---

## Demonstration

### Experience COSMOGEN

<!-- REPLACE YOUR_VIDEO_URL WITH YOUR ACTUAL DEMONSTRATION VIDEO LINK -->

[![Watch COSMOGEN in action](assets/demo-thumbnail.png)](https://github.com/user-attachments/assets/dabd32de-15aa-47fd-a184-1dda4712eeaf)

*Click the image above to watch the full simulation demonstration.*

### Stellar evolution through gravitational interactions

| Stable orbital system | Incoming stellar encounter |
| :---: | :---: |
| ![Stable system](assets/orbital-system.png) | ![Stellar encounter](assets/stellar-encounter.png) |
| Thousands of particles orbit a central star. | A massive incoming star disrupts the gravitational equilibrium. |

| Gravitational disruption | Stellar merger |
| :---: | :---: |
| ![Gravitational disruption](assets/disruption.png) | ![Stellar merger](assets/stellar-merger.png) |
| Orbital structures deform under competing gravitational forces. | Colliding celestial bodies combine into a single massive object. |

---

## Core Features

### Stellar Dynamics

- Real-time three-dimensional gravitational interactions.
- Multi-body Newtonian gravitational physics.
- Dynamic stellar encounters.
- Procedurally initialized orbital particle systems.
- Binary star configuration support.
- Emergent orbital disruption and gravitational scattering.

### Particle Simulation

- Support for thousands of simultaneously simulated particles.
- Gravitational acceleration from multiple celestial bodies.
- Orbital velocity initialization.
- Particle absorption upon celestial body contact.
- Batched particle rendering through OpenGL.

### Celestial Collisions

- Radius-based collision detection.
- Mass-conserving stellar mergers.
- Momentum-conserving velocity calculations.
- Centre-of-mass position calculation.
- Volume-based merged radius calculation.

### Custom Graphics Engine

- Procedural UV-sphere mesh generation.
- GLSL vertex and fragment shaders.
- Vertex Array Objects, Vertex Buffer Objects and Element Buffer Objects.
- HDR framebuffer rendering.
- Gaussian blur-based bloom.
- Tone mapping and gamma correction.
- Interactive 3D orbital camera.
- Dynamic framebuffer resizing.

### Simulation Control

- Fixed-timestep physics integration.
- Pause and resume functionality.
- Adjustable simulation speed.
- Interactive incoming star generation.
- Real-time rendering independent of the physics timestep.

---

## Visual Gallery

### The Birth of an Orbital System

![Orbital system](<img width="1156" height="590" alt="Screenshot 2026-12-02 031158" src="https://github.com/user-attachments/assets/093bb04c-e1c1-42a5-8656-d769ec14b7be" />
)

A central stellar body surrounded by thousands of gravitationally influenced particles.

### A Visitor from Deep Space

![Incoming star](<img width="1445" height="787" alt="Screenshot 2026-12-02 031253" src="https://github.com/user-attachments/assets/cf6fff0b-6288-49f6-bd12-7ebd36250311" />)

A massive incoming star introduces a new gravitational influence into an established system.

### The Emergence of Chaos

![Chaos](<img width="1572" height="907" alt="Screenshot 2026-12-02 031320" src="https://github.com/user-attachments/assets/16d48a66-e026-4236-9f39-9f8d3e15d1c9" />
)

Competing gravitational forces perturb previously stable orbital trajectories, causing matter to scatter, accelerate and redistribute.

### When Stars Collide

![Collision](<img width="1123" height="691" alt="Screenshot 2026-12-02 031450" src="https://github.com/user-attachments/assets/5c3c6648-9b6d-4d85-b1f3-905d3fadf5b8" />
)

Celestial bodies merge through calculated physical interactions, conserving total mass and linear momentum in the simplified model.

---

## System Architecture

COSMOGEN separates its simulation logic from its graphics infrastructure, allowing physical calculations and visual representations to evolve independently.

```mermaid
flowchart TD
    A[Application] --> B[Input Manager]
    A --> C[Simulation Clock]
    A --> D[Physics Engine]
    A --> E[Graphics Engine]

    B --> F[3D Camera]

    C --> D

    D --> G[Body System]
    D --> H[Particle System]

    G --> I[Gravity Engine]
    G --> J[Collision Engine]

    H --> I
    H --> K[Absorption Engine]

    E --> L[Star Renderer]
    E --> M[Particle Renderer]

    L --> N[HDR Framebuffer]
    M --> N

    N --> O[Bloom Renderer]
    O --> P[Screen Renderer]

    P --> Q[Final Frame]
```

### Architecture Principles

- Separation of concerns.
- Modular physics and graphics components.
- Object-oriented design.
- Explicit GPU resource management.
- Fixed-step simulation architecture.
- Reusable rendering infrastructure.

---

## Physics Engine

### 1. Newtonian Gravitation

Gravitational interactions between celestial bodies are calculated using Newton's law of universal gravitation.

$$
F = G\frac{m_1m_2}{r^2}
$$

The engine calculates the gravitational contribution of surrounding celestial bodies and updates their accelerations accordingly.

A softening parameter reduces numerical instability when objects approach extremely small separation distances.

$$
\mathbf{a}_i =
G\sum_{j\ne i}
\frac{m_j(\mathbf{r}_j-\mathbf{r}_i)}
{(\lVert\mathbf{r}_j-\mathbf{r}_i\rVert^2+\epsilon^2)^{3/2}}
$$

COSMOGEN uses normalized simulation units rather than astronomical SI-scale values.

### 2. Orbital Mechanics

Particles are initialized with tangential velocities based on the circular orbital velocity equation.

$$
v=\sqrt{\frac{GM}{r}}
$$

This produces an orbiting particle disk around the central stellar body.

When additional massive objects enter the system, gravitational perturbations naturally alter the existing particle trajectories.

### 3. Numerical Integration

The simulation uses semi-implicit Euler integration.

$$
\mathbf{v}_{t+\Delta t}
=
\mathbf{v}_t+\mathbf{a}_t\Delta t
$$

$$
\mathbf{x}_{t+\Delta t}
=
\mathbf{x}_t+\mathbf{v}_{t+\Delta t}\Delta t
$$

A fixed timestep separates physics calculations from variable rendering frame rates.

This improves consistency and reduces frame-rate-dependent simulation behaviour.

### 4. Stellar Merging

A collision occurs when the distance between two celestial bodies becomes smaller than or equal to their combined radii.

$$
d\leq r_1+r_2
$$

The resulting body's mass is calculated as:

$$
M=m_1+m_2
$$

Its velocity is determined through conservation of linear momentum:

$$
\mathbf{v}_{merged}
=
\frac{m_1\mathbf{v}_1+m_2\mathbf{v}_2}
{m_1+m_2}
$$

The merged radius is calculated by combining the approximate spherical volumes of both bodies:

$$
R=\sqrt[3]{r_1^3+r_2^3}
$$

### 5. Particle Absorption

Particles entering the radius of a celestial body are removed from the simulation.

The collision condition uses squared distances to avoid unnecessary square-root calculations.

$$
\lVert\mathbf{p}-\mathbf{c}\rVert^2\leq R^2
$$

Particles are treated as test particles and do not contribute to the gravitational mass of celestial bodies.

---

## Rendering Pipeline

COSMOGEN implements a custom multipass OpenGL rendering pipeline.

```mermaid
flowchart TD
    A[Procedural Geometry] --> C[Vertex Shader]
    B[Particle Positions] --> C
    C --> D[Fragment Shader]
    D --> E[HDR Scene Framebuffer]
    E --> F[Brightness Extraction]
    F --> G[Horizontal Gaussian Blur]
    G --> H[Vertical Gaussian Blur]
    H --> I[Bloom Texture]
    E --> J[HDR Composition]
    I --> J
    J --> K[Tone Mapping]
    K --> L[Gamma Correction]
    L --> M[Final Screen Output]
```

### High Dynamic Range Rendering

HDR framebuffer textures preserve lighting intensities beyond the standard display colour range.

### Bloom

Bright regions are extracted and processed through separable Gaussian blur passes, creating smooth luminous halos around stellar bodies.

### Tone Mapping

High-intensity scene colours are mapped into the displayable range using exponential tone mapping.

$$
C_{mapped}=1-e^{-C_{HDR}}
$$

### Procedural Geometry

Stellar meshes are generated mathematically using spherical coordinates instead of externally imported models.

This provides direct control over mesh resolution, vertex positions, normals and index generation.

<!-- UPLOAD A SCREENSHOT SHOWING THE BLOOM EFFECT -->

![HDR and bloom rendering](assets/rendering.png)

*Procedural stellar geometry rendered using the custom HDR and bloom pipeline.*

---

## Technology Stack

| Technology | Purpose |
|---|---|
| Java 21 | Core application and simulation logic |
| LWJGL | Native graphics and windowing bindings |
| OpenGL 3.3 | Hardware-accelerated rendering |
| GLSL | GPU shader programming |
| GLFW | Window management and input handling |
| JOML | Vector, matrix and transformation mathematics |
| Maven | Dependency management and build system |
| Git | Version control |

---

## Project Structure

```text
COSMOGEN/
│
├── src/
│   └── main/
│       └── java/
│           └── cosmogen/
│               │
│               ├── core/
│               │   └── Application.java
│               │
│               ├── graphics/
│               │   ├── Camera.java
│               │   ├── Shader.java
│               │   ├── StarRenderer.java
│               │   ├── ParticleRenderer.java
│               │   ├── HDRFramebuffer.java
│               │   ├── BloomRenderer.java
│               │   └── ScreenRenderer.java
│               │
│               ├── input/
│               │   └── InputManager.java
│               │
│               └── physics/
│                   ├── BodyType.java
│                   ├── CelestialBody.java
│                   ├── BodySystem.java
│                   ├── Particle.java
│                   ├── ParticleSystem.java
│                   ├── GravityEngine.java
│                   ├── CollisionEngine.java
│                   ├── AbsorptionEngine.java
│                   └── SimulationClock.java
│
├── assets/
├── pom.xml
└── README.md
```

---

## Getting Started

### Prerequisites

- Java Development Kit 21
- Apache Maven
- OpenGL 3.3-compatible graphics hardware
- Git
- IntelliJ IDEA or another Java-compatible IDE

### Installation

Clone the repository:

```bash
git clone YOUR_REPOSITORY_URL
```

Navigate to the project directory:

```bash
cd COSMOGEN
```

Resolve dependencies and compile:

```bash
mvn clean compile
```

Open the Maven project in IntelliJ IDEA and run the application's main entry point.

Ensure that your installed graphics drivers support the required OpenGL version.

---

## Controls

| Input | Action |
|---|---|
| Mouse interaction | Orbit the camera |
| Mouse scroll | Zoom in and out |
| F | Launch an incoming massive star |
| 1 | Normal simulation speed |
| 2 | 5x requested simulation speed |
| 3 | 10x requested simulation speed |
| 4 | 50x requested simulation speed |
| Space | Pause or resume simulation |

Actual simulation throughput depends on the available computing resources.

---

## Computational Complexity

Let **B** represent the number of massive celestial bodies and **P** represent the number of test particles.

| Operation | Time Complexity |
|---|---|
| Celestial gravitational interactions | O(B²) |
| Particle gravitational interactions | O(P × B) |
| Celestial collision detection | O(B²) |
| Particle absorption | O(P × B) |
| Particle position integration | O(P) |

Particles are rendered in batches to reduce CPU-to-GPU draw call overhead.

The current implementation prioritizes simplicity, mathematical clarity and direct control over the simulation pipeline.

---

## Engineering Challenges

Building COSMOGEN involved solving several challenges beyond implementing gravitational equations.

| Challenge | Approach |
|---|---|
| Frame-rate-dependent physics | Fixed-timestep simulation |
| Extreme gravitational acceleration | Gravitational softening |
| Abrupt celestial collisions | Mass and momentum-based merging |
| High-intensity stellar lighting | HDR rendering and bloom |
| Rendering thousands of particles | Dynamic vertex buffers and batched rendering |
| Incorrect shader bindings | Separation of geometry rendering and fullscreen post-processing |
| GPU resource management | Explicit OpenGL resource cleanup |
| Window resizing | Dynamic framebuffer and projection updates |

These challenges provided practical experience in debugging rendering pipelines, managing simulation state and understanding the relationship between CPU-side application logic and GPU-side execution.

---

## Development Milestones

- [x] OpenGL application infrastructure
- [x] Interactive 3D camera
- [x] Procedural stellar mesh
- [x] Custom GLSL shaders
- [x] HDR rendering pipeline
- [x] Bloom post-processing
- [x] Orbital particle simulation
- [x] Multi-body gravitational physics
- [x] Dynamic stellar encounters
- [x] Fixed-timestep simulation
- [x] Simulation time controls
- [x] Stellar collision and merging
- [x] Particle absorption

---

## Scientific Limitations

COSMOGEN is an experimental computational physics project rather than a research-grade astrophysics simulator.

The current version uses:

- Newtonian gravitational mechanics.
- Normalized simulation units.
- Approximate spherical collision geometry.
- Perfectly inelastic celestial mergers.
- Non-self-gravitating test particles.
- Semi-implicit Euler integration.
- Artistic stellar lighting.

It does not model stellar hydrodynamics, nuclear fusion, general relativity or detailed astrophysical material properties.

Discrete collision detection may also miss sufficiently fast objects that cross a collision boundary between simulation steps.

These simplifications allow COSMOGEN to focus on interactive visualization and the fundamentals of computational physics.

---

## What I Learned

Through the development of COSMOGEN, I explored:

- Computer graphics fundamentals.
- GPU rendering architecture.
- Mathematical modelling of physical systems.
- Numerical integration.
- Vector and matrix mathematics.
- Real-time application development.
- Shader programming.
- Resource lifecycle management.
- Object-oriented software architecture.
- Systematic debugging of complex graphical applications.

COSMOGEN was built as an exploration of how fundamental mathematical principles can be translated into an interactive software system.

---

## References

- [LWJGL Documentation](https://www.lwjgl.org/)
- [OpenGL Wiki](https://www.khronos.org/opengl/wiki/)
- [LearnOpenGL](https://learnopengl.com/)
- [JOML](https://github.com/JOML-CI/JOML)
- [Newton's Law of Universal Gravitation](https://en.wikipedia.org/wiki/Newton%27s_law_of_universal_gravitation)
- [N-body Simulation](https://en.wikipedia.org/wiki/N-body_simulation)

---

<div align="center">

## C O S M O G E N

**Complex behaviour. Fundamental equations. Infinite curiosity.**

*Built from scratch with Java, mathematics and OpenGL.*

If you find this project interesting, consider leaving a star.

</div>
