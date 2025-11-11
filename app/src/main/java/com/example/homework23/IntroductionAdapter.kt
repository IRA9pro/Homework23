package com.example.homework23

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.airbnb.lottie.LottieAnimationView
import com.bumptech.glide.Glide
import com.example.homework23.databinding.ItemIntroductionBinding

class IntroductionAdapter(
    val introList: List<IntroductionModel>,
    val onStart: () -> Unit,
    val onSkip: (Int) -> Unit
) :
    RecyclerView.Adapter<IntroductionAdapter.IntroductionViewHolder>() {
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): IntroductionViewHolder {
        return IntroductionViewHolder(
            ItemIntroductionBinding.inflate(
                LayoutInflater.from(parent.context),
                parent,
                false
            )
        )
    }

    override fun onBindViewHolder(
        holder: IntroductionViewHolder,
        position: Int
    ) {
        holder.onBind(introList[position], position)
    }

    override fun getItemCount(): Int {
        return introList.size
    }

    inner class IntroductionViewHolder(private val binding: ItemIntroductionBinding) :
        RecyclerView.ViewHolder(binding.root) {
        fun onBind(introModel: IntroductionModel, position: Int) {
            binding.apply {
                tvTitle.text = introModel.title
                tvDescription.text = root.context.getString(introModel.description)

//                val animationView = tvImage
//                animationView.setAnimation(introModel.ImageID)
//                animationView.playAnimation()

                Glide.with(root).asGif().load(introModel.ImageID).into(tvImage)

                btnStart.setOnClickListener { onStart() }
                btnSkip.setOnClickListener { onSkip(position) }

                if (position == introList.size - 1)
                    btnSkip.visibility = View.INVISIBLE
                else btnStart.visibility = View.INVISIBLE

                if (position == 0) indicator1.setBackgroundColor(ContextCompat.getColor(root.context, R.color.orange))
                if (position == 1) indicator2.setBackgroundColor(ContextCompat.getColor(root.context, R.color.orange))
                if (position == 2) indicator3.setBackgroundColor(ContextCompat.getColor(root.context, R.color.orange))
            }
        }
    }
}