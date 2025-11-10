package se.avelon.consumer

import android.content.ComponentName
import android.content.Intent
import android.content.ServiceConnection
import android.os.Bundle
import android.os.IBinder
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import se.avelon.consumer.ui.theme.ConsumerTheme
import se.avelon.iface.IMyAidlInterface

class MainActivity : ComponentActivity(), ServiceConnection {
    companion object {
        val TAG = "@@." + MainActivity::class.java.simpleName
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        Log.i(TAG, "onCreate()")
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        setContent {
            ConsumerTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Greeting(
                        name = "Android",
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }

        Log.i(TAG, "bindToService()")
        //val intent = Intent("se.avelon.producer.BIND")
        //intent.setPackage("se.avelon.producer")

        val intent = Intent()
        intent.component = ComponentName("se.avelon.producer", "se.avelon.producer.MyProducerService")

        val result = bindService(intent, this, BIND_AUTO_CREATE)

        Log.e(TAG, "result=$result")
    }

    override fun onDestroy() {
        Log.i(TAG, "onDestroy")
        super.onDestroy()
    }
    override fun onServiceConnected(name: ComponentName?, service: IBinder?) {
        Log.i(TAG, "onServiceConnected()")

        val producer = IMyAidlInterface.Stub.asInterface(service)
        producer.basicTypes(1, 1L, false, 1f, 1.0, "1")
    }

    override fun onServiceDisconnected(name: ComponentName?) {
        Log.i(TAG, "onServiceDisconnected()")
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello Consumer: $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    ConsumerTheme {
        Greeting("Android")
    }
}