#!/bin/bash

# --- AYARLAR ---

TARGET_IP="192.168.X.XX"
PORT="8080"


OUTPUT_DIR=~/lab_results
mkdir -p $OUTPUT_DIR

echo "=================================================="
echo "   NoSQL PERFORMANS TESTLERI (UBUNTU)"
echo "   Hedef: http://$TARGET_IP:$PORT"
echo "   Sonuclar: $OUTPUT_DIR klasorune kaydedilecek"
echo "=================================================="



echo "[1/6] Redis Siege Testi yapiliyor..."
siege -H "Accept: application/json" -c10 -r100 "http://$TARGET_IP:$PORT/nosql-lab-rd/student_no=2025000001" > $OUTPUT_DIR/redis-siege.results 2>&1

echo "[2/6] Hazelcast Siege Testi yapiliyor..."
siege -H "Accept: application/json" -c10 -r100 "http://$TARGET_IP:$PORT/nosql-lab-hz/student_no=2025000001" > $OUTPUT_DIR/hz-siege.results 2>&1

echo "[3/6] MongoDB Siege Testi yapiliyor..."
siege -H "Accept: application/json" -c10 -r100 "http://$TARGET_IP:$PORT/nosql-lab-mon/student_no=2025000001" > $OUTPUT_DIR/mongodb-siege.results 2>&1


echo "[4/6] Redis Kosum Zamani (Time) Testi..."
(time seq 1 100 | xargs -n1 -P10 -I{} curl -s "http://$TARGET_IP:$PORT/nosql-lab-rd/student_no=2025000001") 2> $OUTPUT_DIR/redis-time.results

echo "[5/6] Hazelcast Kosum Zamani (Time) Testi..."
(time seq 1 100 | xargs -n1 -P10 -I{} curl -s "http://$TARGET_IP:$PORT/nosql-lab-hz/student_no=2025000001") 2> $OUTPUT_DIR/hz-time.results

echo "[6/6] MongoDB Kosum Zamani (Time) Testi..."
(time seq 1 100 | xargs -n1 -P10 -I{} curl -s "http://$TARGET_IP:$PORT/nosql-lab-mon/student_no=2025000001") 2> $OUTPUT_DIR/mongodb-time.results

echo "=================================================="
echo "   TUM TESTLER TAMAMLANDI!"
echo "=================================================="
