PyTorch CPU vs GPU Benchmark

Objective

Investigate the performance differences between CPU and GPU matrix multiplication under different matrix sizes.

Environment

* OS: Windows
* GPU: NVIDIA GeForce RTX 5060 Laptop GPU
* Python: 3.12
* PyTorch: 2.11.0+cu128
* Libraries: NumPy, Matplotlib

Methodology

* Test seven different square matrix sizes from 32 to 4096.
* Perform three warm-up iterations.
* Perform ten timed iterations.
* Use CUDA synchronization for accurate wall-clock timing.
* Calculate the median execution time.
* Calculate the GPU speedup ratio.

Results

The GPU is slower for small matrices due to computational overhead.

For larger matrices, GPU parallel computing provides a significant performance advantage.

The maximum observed speedup is approximately 8.10x at a matrix size of 4096 × 4096.

Limitations

The benchmark excludes CPU-to-GPU data transfer time. Results may vary depending on hardware conditions, system load, and software configuration.

Usage

python benchmark.py
python visualize.py

Conclusion

GPU acceleration is particularly effective for sufficiently large matrix multiplication workloads. This experiment provides a practical foundation for understanding GPU computing in deep learning.