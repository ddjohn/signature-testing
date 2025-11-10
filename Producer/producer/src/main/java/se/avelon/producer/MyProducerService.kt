package se.avelon.producer

import android.app.Service
import android.content.Intent
import android.os.IBinder
import android.util.Log
import se.avelon.iface.IMyAidlInterface

class MyProducerService : Service() {
    companion object {
        val TAG =  "@@." + MyProducerService::class.java.simpleName
    }

    override fun onCreate() {
        Log.i(TAG, "onCreate()")
        super.onCreate()
    }

    override fun onBind(intent: Intent): IBinder {
        Log.i(TAG, "onBind()")

        return object: IMyAidlInterface.Stub() {
            override fun basicTypes(anInt: Int, aLong: Long, aBoolean: Boolean, aFloat: Float, aDouble: Double, aString: String?) {
                Log.i(TAG, "basicTypes()")
            }
        }
    }
}