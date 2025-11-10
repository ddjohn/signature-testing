#!/bin/bash

adb uninstall se.avelon.producer
adb uninstall se.avelon.consumer
apksigner sign -ks keystore.jks --ks-pass pass:android --ks-key-alias $1 consumer-debug.apk
apksigner sign -ks keystore.jks --ks-pass pass:android --ks-key-alias $2 producer-debug.apk
adb install consumer-debug.apk
adb install producer-debug.apk
adb logcat -c
adb shell am start -n se.avelon.consumer/.MainActivity
sleep 5
adb logcat -d | grep @@.MyProducerService
