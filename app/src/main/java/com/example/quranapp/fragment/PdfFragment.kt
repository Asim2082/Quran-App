package com.example.quranapp.fragment
import android.annotation.SuppressLint
import android.graphics.Bitmap
import android.graphics.Color
import android.graphics.pdf.PdfRenderer
import android.os.Bundle
import android.os.ParcelFileDescriptor
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.graphics.createBitmap
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.quranapp.adapter.PdfAdapter
import com.example.quranapp.databinding.FragmentPdfBinding
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.io.File
class PdfFragment : Fragment() {
    private lateinit var binding: FragmentPdfBinding
    private var surahNumber: Int = 1
    private val pageBitmaps = mutableListOf<Bitmap>()
    private lateinit var pdfAdapter: PdfAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        surahNumber = arguments?.getInt("surahPdf", 1) ?: 1
    }
    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        binding = FragmentPdfBinding.inflate(inflater, container, false)
        binding.recyclerViewPdf.layoutManager = LinearLayoutManager(context)
        pdfAdapter = PdfAdapter(pageBitmaps)
        binding.recyclerViewPdf.adapter = pdfAdapter
        loadPdfPages()
        return binding.root
    }
    @SuppressLint("NotifyDataSetChanged")
    private fun loadPdfPages() {
        val fileName = when (surahNumber) {
            1 -> "pdf_Surah-Fatiha.pdf"
            2 -> "pdf_Surah-Baqarah.pdf"
            3 -> "pdf-Surah-Al-Imran.pdf"
            4 -> "pdf_Surah-Nisa.pdf"
            36 -> "pdf_Surah-Yaseen.pdf"
            67 -> "pdf_Surah-Mulk.pdf"
            else -> "pdf_Surah-Fatiha.pdf"
        }
        binding.loadingPDF.visibility = View.VISIBLE
        lifecycleScope.launch(Dispatchers.IO) {
            try {
                val context = requireContext()
                val file = File(context.cacheDir, fileName)
                if (!file.exists() || file.length() == 0L) {
                    context.assets.open(fileName).use { inputStream ->
                        file.outputStream().use { outputStream ->
                            inputStream.copyTo(outputStream)
                        }
                    }
                }
                val parcelFileDescriptor = ParcelFileDescriptor.open(file, ParcelFileDescriptor.MODE_READ_ONLY)
                val renderer = PdfRenderer(parcelFileDescriptor)
                val newBitmaps = mutableListOf<Bitmap>()
                for (i in 0 until renderer.pageCount) {
                    val page = renderer.openPage(i)
                    var renderWidth = page.width
                    var renderHeight = page.height
                    if (renderWidth > 1080) {
                        val ratio = 1080f / renderWidth
                        renderWidth = 1080
                        renderHeight = (renderHeight * ratio).toInt()
                    }
                    val bitmap = createBitmap(renderWidth, renderHeight, Bitmap.Config.ARGB_8888)
                    bitmap.eraseColor(Color.WHITE)
                    page.render(bitmap, null, null, PdfRenderer.Page.RENDER_MODE_FOR_DISPLAY)
                    newBitmaps.add(bitmap)
                    page.close()
                }
                renderer.close()
                parcelFileDescriptor.close()

                withContext(Dispatchers.Main) {
                    pageBitmaps.clear()
                    pageBitmaps.addAll(newBitmaps)
                    pdfAdapter.notifyDataSetChanged()
                    binding.loadingPDF.visibility = View.GONE
                }
            } catch (e: Throwable) {
                e.printStackTrace()
                withContext(Dispatchers.Main) {
                    binding.loadingPDF.visibility = View.GONE
                }
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        for (bitmap in pageBitmaps) {
            if (!bitmap.isRecycled) {
                bitmap.recycle()
            }
        }
        pageBitmaps.clear()
    }
}
