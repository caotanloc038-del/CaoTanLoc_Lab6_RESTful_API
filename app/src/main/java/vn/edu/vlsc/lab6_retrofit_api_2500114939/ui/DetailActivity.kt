package vn.edu.vlsc.lab6_retrofit_api_2500114939.ui

import android.os.Bundle
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import coil.load
import vn.edu.vlsc.lab6_retrofit_api_2500114939.databinding.ActivityDetailBinding
import vn.edu.vlsc.lab6_retrofit_api_2500114939.viewmodel.DetailViewModel

class DetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDetailBinding

    private val viewModel: DetailViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        binding = ActivityDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { v, insets ->
            val systemBars = insets.getInsets(
                WindowInsetsCompat.Type.systemBars()
            )

            v.setPadding(
                systemBars.left,
                systemBars.top,
                systemBars.right,
                systemBars.bottom
            )

            insets
        }

        val productId = intent.getIntExtra("PRODUCT_ID", -1)

        binding.btnBack.setOnClickListener {
            finish()
        }

        if (productId == -1) {
            binding.tvError.text = "Không tìm thấy sản phẩm"
            binding.tvError.visibility = View.VISIBLE
            return
        }

        observeViewModel()

        viewModel.loadProduct(productId)
    }

    private fun observeViewModel() {

        viewModel.product.observe(this) { product ->

            binding.tvTitle.text = product.title

            binding.tvPrice.text =
                String.format("$%.2f", product.price)

            binding.tvDescription.text = product.description

            binding.tvRating.text = product.rating?.let {
                "★ ${it.rate}/5 (${it.count} đánh giá)"
            } ?: "Chưa có đánh giá"

            binding.imgProduct.load(product.imageUrl) {
                crossfade(true)
            }

            binding.tvError.visibility = View.GONE
        }

        viewModel.isLoading.observe(this) { loading ->

            binding.progressBar.visibility =
                if (loading) View.VISIBLE else View.GONE
        }

        viewModel.errorMessage.observe(this) { error ->

            if (error != null) {
                binding.tvError.text = error
                binding.tvError.visibility = View.VISIBLE
            } else {
                binding.tvError.visibility = View.GONE
            }
        }
    }
}