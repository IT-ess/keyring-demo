package io.crates.keyring

import android.content.Context

class Keyring {
  companion object {
    init {
      // see Note 1, below
      System.loadLibrary("android_native_keyring_store")
    }
    external fun initializeNdkContext(context: Context);
  }
}