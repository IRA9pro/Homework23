package com.example.homework23

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.navigation.NavOptions
import androidx.navigation.fragment.findNavController
import com.example.homework23.databinding.FragmentIntroductionBinding

class IntroductionFragment : Fragment() {

    lateinit var binding: FragmentIntroductionBinding
    lateinit var adapter: IntroductionAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        binding = FragmentIntroductionBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        adapter = IntroductionAdapter(getList(), ::onClickStart, ::onClickStop)

        binding.vpIntro.adapter = adapter
    }

    fun getList(): List<IntroductionModel> {
        return listOf(
            IntroductionModel("Convenience", R.string.intro_description1, R.drawable.gif_intro1),
            IntroductionModel("Organization", R.string.intro_description2, R.drawable.gif_intro2),
            IntroductionModel("Synchronization", R.string.intro_description3, R.drawable.gif_intro3)
        )
    }

    private fun onClickStart() {
        findNavController().navigate(R.id.action_introductionFragment_to_mainFragment,
            null,
            NavOptions.Builder().setPopUpTo(R.id.introductionFragment, true)
                .build())
    }

    private fun onClickStop(position: Int) {
        binding.vpIntro.currentItem = position + 1
    }
}