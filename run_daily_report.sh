#!/bin/bash

# 1. 告訴電腦去哪裡找 sbt (加上這行最保險)
export PATH=$PATH:/usr/local/bin:/opt/homebrew/bin

# 2. ⚠️ 把下面這行換成你剛剛用 pwd 查到的路徑！
cd /Users/vian 

# 3. 執行程式
echo "⏰ 開始執行自動報表: $(date)" >> report.log
sbt run >> report.log 2>&1
echo "✅ 執行結束" >> report.log
echo "---------------------------------" >> report.log
