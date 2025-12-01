package com.example.selfproject10_2

import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.RatingBar
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class ResultActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.result)

        val voteResult = intent.getIntArrayExtra("VoteCount") ?: return
        val imageName = intent.getStringArrayExtra("ImageName") ?: return
        val maxIndex = intent.getIntExtra("MaxIndex", 0)

        // ★ PDF 38페이지 핵심: 최다 득표 표시
        val tvMost = findViewById<TextView>(R.id.tvMostVoted)
        val imgMost = findViewById<ImageView>(R.id.imgMostVoted)

        tvMost.text = imageName[maxIndex]

        val imageResId = arrayOf(
            R.drawable.pic1, R.drawable.pic2, R.drawable.pic3,
            R.drawable.pic4, R.drawable.pic5, R.drawable.pic6,
            R.drawable.pic7, R.drawable.pic8, R.drawable.pic9
        )

        imgMost.setImageResource(imageResId[maxIndex])


        // 아래 리스트(작품명 + Rating)
        val tvIds = arrayOf(
            R.id.tv1, R.id.tv2, R.id.tv3,
            R.id.tv4, R.id.tv5, R.id.tv6,
            R.id.tv7, R.id.tv8, R.id.tv9
        )

        val rbarIds = arrayOf(
            R.id.rbar1, R.id.rbar2, R.id.rbar3,
            R.id.rbar4, R.id.rbar5, R.id.rbar6,
            R.id.rbar7, R.id.rbar8, R.id.rbar9
        )

        // ★ PDF 38페이지 구조 그대로: 배열로 채움
        for (i in voteResult.indices) {
            findViewById<TextView>(tvIds[i]).text = imageName[i]
            findViewById<RatingBar>(rbarIds[i]).rating = voteResult[i].toFloat()
        }

        findViewById<Button>(R.id.btnReturn).setOnClickListener {
            finish()
        }
    }
}
