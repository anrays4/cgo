# Starfish Optimization Algorithm (SFOA)

## Introduction and Background

The Starfish Optimization Algorithm (SFOA) is a recently developed nature-inspired metaheuristic optimization technique introduced by Zhong et al. in 2024. This algorithm draws inspiration from the distinctive behavioral patterns exhibited by starfish in their natural marine habitat, specifically their exploratory movements, predatory strategies, and remarkable regenerative capabilities. As a swarm-intelligence-based approach, SFOA addresses the fundamental challenge inherent to metaheuristic algorithms: achieving an optimal balance between exploration (global search) and exploitation (local search) phases throughout the optimization process.

The biological foundation of SFOA stems from the unique characteristics of starfish (Asteroidea class), marine invertebrates typically possessing five arms radiating from a central disc. These creatures demonstrate sophisticated survival mechanisms despite lacking a centralized brain or conventional circulatory system. The algorithm capitalizes on three primary behavioral aspects: (1) the exploratory behavior enabled by their five arms equipped with light-sensitive organs, (2) their cooperative predatory strategies involving arm coordination and tube feet manipulation, and (3) their extraordinary regenerative capacity allowing complete arm regrowth or even regeneration of an entire organism from a severed limb containing partial central disc tissue.

## Mathematical Formulation and Algorithm Structure

### Population Initialization

The optimization process commences with the initialization phase where starfish positions are randomly distributed within the feasible search space defined by the problem boundaries. The population matrix representing all candidate solutions can be expressed as:

$$\mathbf{X} = \begin{bmatrix}
X_{11} & X_{12} & \cdots & X_{1D} \\
X_{21} & X_{22} & \cdots & X_{2D} \\
\vdots & \vdots & \ddots & \vdots \\
X_{N1} & X_{N2} & \cdots & X_{ND}
\end{bmatrix}_{N \times D}$$
(1)

where $\mathbf{X}$ denotes the position matrix with dimensions $N \times D$, $N$ represents the population size (number of starfish), and $D$ indicates the dimensionality of the optimization problem. Each element within this matrix is initialized according to:

$$X_{ij} = l_j + r(u_j - l_j), \quad i = 1,2,\ldots,N, \quad j = 1,2,\ldots,D$$
(2)

where $X_{ij}$ represents the position of the $i$-th starfish in the $j$-th dimension, $r$ is a uniformly distributed random number in the interval $(0,1)$, and $u_j$ and $l_j$ denote the upper and lower bounds of the design variables in dimension $j$, respectively. Following initialization, the objective function values are computed for all candidate solutions and stored in a fitness vector for subsequent comparative evaluation.

### Exploration Phase: Adaptive Dimensional Search Strategy

The exploration phase of SFOA simulates the searching behavior of starfish as they navigate their environment using their five arms. A distinctive feature of SFOA is the implementation of a hybrid search pattern that adaptively switches between two strategies based on problem dimensionality, addressing the inherent tradeoff between computational efficiency and search thoroughness.

#### High-Dimensional Search Pattern (D > 5)

For optimization problems where the dimension exceeds five ($D > 5$), SFOA employs a five-dimensional search pattern reflecting the five-arm structure of starfish. This strategy updates five randomly selected dimensions simultaneously, guided by the current global best position:

$$\begin{cases}
Y_{i,p}^T = X_{i,p}^T + a_1(X_{best,p}^T - X_{i,p}^T)\cos\theta, & r \leq 0.5 \\
Y_{i,p}^T = X_{i,p}^T - a_1(X_{best,p}^T - X_{i,p}^T)\sin\theta, & r > 0.5
\end{cases}$$
(3)

where $Y_{i,p}^T$ and $X_{i,p}^T$ represent the updated and current positions of the $i$-th starfish in dimension $p$, respectively, and $X_{best,p}^T$ denotes the best position found thus far in dimension $p$. The parameter $p$ represents five randomly selected dimensions from the total $D$ dimensions. The coefficients $a_1$ and $\theta$ are computed as:

$$a_1 = (2r - 1)\pi$$
(4)

$$\theta = \frac{\pi}{2} \cdot \frac{T}{T_{max}}$$
(5)

where $T$ indicates the current iteration number and $T_{max}$ represents the maximum number of iterations. The sine and cosine terms in Equation (3) provide equal probability for the starfish arms to rotate left or right during exploration, mimicking the spontaneous movement patterns observed in nature. The parameter $a_1$ is randomly regenerated for each candidate and iteration, while $\theta$ varies progressively with iteration count within the range $[0, \pi/2]$, controlling the magnitude of directional change.

To maintain solution feasibility, boundary checking is performed after position updates:

$$X_{i,p}^{T+1} = \begin{cases}
Y_{i,p}^T, & l_{b,p} \leq Y_{i,p}^T \leq u_{b,p} \\
X_{i,p}^T, & \text{otherwise}
\end{cases}$$
(6)

where $l_{b,p}$ and $u_{b,p}$ represent the lower and upper boundaries for dimension $p$. If the updated position violates constraints, the starfish retains its previous position rather than moving to an infeasible location.

#### Low-Dimensional Search Pattern (D ≤ 5)

For problems with dimensionality not exceeding five ($D \leq 5$), SFOA switches to a unidimensional search pattern where only a single arm (dimension) is updated per iteration. This approach leverages information from randomly selected neighboring starfish:

$$Y_{i,q}^T = E_t X_{i,p}^T + A_1(X_{k_1,p}^T - X_{i,p}^T) + A_2(X_{k_2,p}^T - X_{i,p}^T)$$
(7)

where $X_{k_1,p}^T$ and $X_{k_2,p}^T$ are the positions of two randomly selected starfish in dimension $p$, $A_1$ and $A_2$ are random numbers uniformly distributed in $(-1, 1)$, and $p$ is a randomly chosen dimension. The energy parameter $E_t$ models the metabolic energy available to the starfish for movement:

$$E_t = \frac{T_{max} - T}{T_{max}} \cos\theta$$
(8)

This energy term decreases as iterations progress, reflecting the reduced exploratory capacity as the algorithm converges. The boundary checking procedure described in Equation (6) is similarly applied to maintain constraint satisfaction.

### Exploitation Phase: Predation and Regeneration Mechanisms

The exploitation phase incorporates two distinct behavioral strategies: predatory pursuit and regenerative recovery. These mechanisms work synergistically to intensify the search around promising regions while maintaining population diversity.

#### Predatory Behavior: Parallel Bidirectional Search

The predation strategy simulates cooperative hunting where starfish coordinate their movements toward prey. SFOA implements this through a parallel two-directional search mechanism that utilizes both the global best position and information from randomly selected population members. First, five distances between the current best solution and randomly selected starfish are calculated:

$$d_m = (X_{best}^T - X_{mp}^T), \quad m = 1,\ldots,5$$
(9)

where $d_m$ represents the distance vectors and $mp$ denotes five randomly selected starfish indices. Subsequently, two of these distance vectors are randomly chosen to guide the position update:

$$Y_i^T = X_i^T + r_1 d_{m_1} + r_2 d_{m_2}$$
(10)

where $r_1$ and $r_2$ are random coefficients in $(0,1)$, and $d_{m_1}$ and $d_{m_2}$ are two randomly selected distance vectors from $d_m$. This parallel bidirectional search enables simultaneous forward and backward movement among population members, enhancing the algorithm's ability to escape local optima through diverse search directions.

#### Regeneration Behavior: Diversity Preservation

Starfish possess an exceptional regenerative ability, capable of regrowing lost arms or even generating a complete organism from a fragment. This biological phenomenon is modeled in SFOA as a special updating mechanism applied exclusively to the last individual in the population ($i = N$), representing the most vulnerable member. The regeneration process follows:

$$Y_i^T = \exp\left(-\frac{T \times N}{T_{max}}\right) X_i^T$$
(11)

This exponential decay function simulates the slow regeneration process observed in nature, with the starfish position contracting gradually toward the origin. The regeneration phase serves a critical role in maintaining population diversity and preventing premature convergence, despite being applied to only a single individual per iteration. After position updates in the exploitation phase, boundary constraints are enforced:

$$X_{b,i}^{T+1} = \begin{cases}
l_b, & Y_{b,i}^T < l_b \\
u_b, & Y_{b,i}^T > u_b \\
Y_{b,i}^T, & \text{otherwise}
\end{cases}$$
(12)

### Algorithm Implementation and Control Flow

The complete SFOA procedure integrates the exploration and exploitation phases within an iterative framework. At each iteration, the algorithm probabilistically selects between exploration and exploitation with equal probability (typically $G_p = 0.5$). This balanced approach ensures that neither global search nor local refinement dominates the optimization trajectory.

The algorithmic control flow proceeds as follows:

1. **Initialization**: Generate random population within problem boundaries and evaluate initial fitness values
2. **Main Loop**: While termination criterion not satisfied
   - Generate random number $r \in (0,1)$
   - If $r > G_p$: Execute exploration phase with hybrid search pattern
   - Else: Execute exploitation phase with predation and regeneration
   - Evaluate fitness for updated positions
   - Update global best solution
   - Increment iteration counter
3. **Termination**: Output optimal solution and convergence history

The computational complexity of SFOA is $O(N \times T_{max} \times D)$ for the main optimization loop, comparable to other population-based metaheuristics. However, the hybrid search pattern in the exploration phase reduces computational burden for high-dimensional problems by updating only five dimensions rather than the entire solution vector, yielding improved efficiency without sacrificing solution quality.

## Algorithmic Characteristics and Performance

SFOA demonstrates several advantageous characteristics distinguishing it from conventional optimization algorithms. The hybrid dimensional search strategy adaptively balances computational efficiency and search capacity based on problem structure. The parallel bidirectional search in exploitation enables simultaneous exploration of multiple promising directions, reducing susceptibility to local optima. The regeneration mechanism, though applied sparingly, provides a consistent source of population diversity throughout the optimization process.

The algorithm's performance has been extensively validated on benchmark test suites including classical functions, CEC 2017, and CEC 2022 test problems, demonstrating competitive or superior performance compared to established metaheuristics such as Particle Swarm Optimization (PSO), Genetic Algorithm (GA), Grey Wolf Optimizer (GWO), and Marine Predators Algorithm (MPA). The adaptive nature of SFOA's search mechanisms enables effective handling of diverse problem landscapes including unimodal, multimodal, separable, and non-separable functions across varying dimensionalities.

---

**References**:
Zhong, C., Li, G., Meng, Z., Li, H., Yildiz, A. R., & Mirjalili, S. (2024). Starfish optimization algorithm: A bio-inspired metaheuristic for global optimization. Neural Computing and Applications, 37, 3641-3683.
