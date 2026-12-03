FROM python:3.11-slim
WORKDIR /app
ENV PYTHONUNBUFFERED=1
COPY requirements.txt .
RUN pip install --no-cache-dir -r requirements.txt
COPY GOJOARMY_TERMUX.py .
EXPOSE 25022
CMD ["python", "GOJOARMY_TERMUX.py", "--web"]
