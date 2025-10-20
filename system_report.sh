#!/bin/bash
# System Report Script
echo "===== System Report $(date) =====" > system_report.txt
echo "Hostname: $(hostname)" >> system_report.txt
echo "User: $(whoami)" >> system_report.txt
echo "Uptime: $(uptime -p)" >> system_report.txt
echo "Memory usage:" >> system_report.txt
free -h >> system_report.txt
echo "Disk usage:" >> system_report.txt
df -h >> system_report.txt
echo "Java Home: $JAVA_HOME" >> system_report.txt
