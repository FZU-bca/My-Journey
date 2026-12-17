# Local LLM Research Lab — Day 01: Environment Setup Log

**Date:** 2026-12-17  
**Phase:** Local GPU deep learning environment setup

## 1. Hardware and System

- System: Windows, Lenovo Legion Y7000P
- CPU: Intel Core Ultra 7 255HX; RAM: 16 GB (previously reported by the user)
- GPU: NVIDIA GeForce RTX 5060 Laptop GPU, approximately 8 GB VRAM
- NVIDIA driver: 616.56; CUDA 13.4 reported by `nvidia-smi` (driver-supported version, not an installed Toolkit version)
- Git: 2.56.1; Ollama already installed

## 2. Python and Virtual Environment

The existing Python version was 3.14.6. Python 3.12.10 was selected for compatibility with the project's deep learning dependencies.

Setup commands executed in Windows CMD:

```cmd
winget install -e --id Python.Python.3.12
mkdir D:\Local-LLM-Lab
cd /d D:\Local-LLM-Lab
py -3.12 -m venv .venv
.venv\Scripts\activate
python --version
where python
```

Project interpreter: `D:\Local-LLM-Lab\.venv\Scripts\python.exe`

## 3. Dependency Installation

```cmd
python -m pip install torch --index-url https://download.pytorch.org/whl/cu128
python -m pip install numpy
```

| Component | Version / Status |
|---|---|
| Python | 3.12.10 |
| PyTorch | 2.11.0+cu128 |
| CUDA runtime | 12.8 (PyTorch build version) |
| NumPy | 2.5.5 |
| pip | 25.0.1 (update available; not upgraded) |

A separate installation of the full CUDA Toolkit is not required for the current PyTorch operations.

## 4. Issues and Resolutions

- The PyTorch package was approximately 2.8 GB. An initial typo in the CUDA package index was corrected to `cu128`.
- Download speeds through the Japanese proxy node were approximately 87–115 kB/s. Switching to a US proxy node resolved the download issue; the final portion shown in the terminal reached approximately 7.8 MB/s.
- The initial PyTorch import displayed an apparent NumPy initialization warning. NumPy was subsequently installed successfully. Whether the warning has disappeared remains to be verified.

## 5. Verification Experiments

### CUDA availability and GPU detection

```cmd
python -c "import torch; print(torch.__version__); print(torch.cuda.is_available()); print(torch.cuda.get_device_name(0))"
```

Observed output:

```text
2.11.0+cu128
True
NVIDIA GeForce RTX 5060 Laptop GPU
```

### GPU matrix multiplication

```python
import torch
X = torch.ones(5, 3, device='cuda')
W = torch.ones(3, 6, device='cuda')
Y = X @ W
print(Y)
print(Y.shape)
print(Y.device)
```

Observed result: a 5 × 6 tensor with every element equal to 3; `torch.Size([5, 6])`; `cuda:0`.

**Result: PASS — GPU matrix multiplication completed successfully.**

## 6. Next Steps (Pending)

- Verify NumPy and PyTorch interoperability:

  ```cmd
  python -c "import torch; import numpy; print(torch.cuda.is_available()); print(torch.ones(1).numpy())"
  ```

- Open `D:\Local-LLM-Lab` in PyCharm and select the existing `.venv\Scripts\python.exe` interpreter without creating another virtual environment.
- Create `benchmark.py` and compare CPU and GPU matrix multiplication performance.
- Study tensors, forward propagation, automatic differentiation, loss functions, and gradient descent before proceeding to local language model fine-tuning.

## 7. Reproducibility and Dependency Snapshot

After activating the virtual environment, execute:

```cmd
python -m pip freeze > requirements.txt
```

This command has not yet been executed. This log is not a complete dependency lockfile. When recreating the environment, install the appropriate CUDA-enabled PyTorch build using the command in Section 3 first.

---

**Record provenance:** Compiled from commands discussed during the setup session, user-reported hardware information, and terminal screenshots. This is a manually documented setup log, not a complete automatically collected system log.
