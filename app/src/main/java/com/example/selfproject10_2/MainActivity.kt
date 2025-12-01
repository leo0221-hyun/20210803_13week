package com.example.selfproject10_2

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    lateinit var btnResult: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val voteCount = IntArray(9)
        val image = arrayOfNulls<ImageView>(9)

        val imageId = arrayOf(
            R.id.iv1, R.id.iv2, R.id.iv3,
            R.id.iv4, R.id.iv5, R.id.iv6,
            R.id.iv7, R.id.iv8, R.id.iv9
        )

        val imageName = arrayOf(
            "독서하는 소녀", "꽃장식 모자 소녀", "부채를 든 소녀",
            "이레느깡 단 베르양", "잠자는 소녀",
            "테라스의 두 자매", "피아노 레슨",
            "피아노 앞의 소녀들", "해변에서"
        )

        // PDF와 동일하게: 배열을 돌면서 OnClickListener 부여
        for (i in imageId.indices) {
            image[i] = findViewById(imageId[i])
            image[i]!!.setOnClickListener {
                voteCount[i]++
                Toast.makeText(
                    applicationContext,
                    "${imageName[i]}: 총 ${voteCount[i]}표",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }

        btnResult = findViewById(R.id.btnResult)
        btnResult.setOnClickListener {

            // PDF 38페이지 방식: 가장 많이 선택된 index 계산
            var maxIndex = 0
            for (i in 1 until voteCount.size) {
                if (voteCount[i] > voteCount[maxIndex]) {
                    maxIndex = i
                }
            }

            val intent = Intent(this, ResultActivity::class.java)
            intent.putExtra("VoteCount", voteCount)
            intent.putExtra("ImageName", imageName)
            intent.putExtra("MaxIndex", maxIndex)
            startActivity(intent)
        }
    }
}
